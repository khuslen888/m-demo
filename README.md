---
papersize: a4
geometry: margin=2cm
mainfont: "Noto Sans"
monofont: "Noto Sans Mono"
tables: true
---


# Шинэ ажилтны шалгалт 1.0

> Жич - бүх controller-н method-ууд MResponse<T> дотор хариу буцаах ёстой.
>
> API-уудын нийцтэй байдлыг хангахын тулд бүх контроллерийн төгсгөлийн цэг (endpoint) нь тухайн
> хариуны төрлөөс хамааран MResponse<T> объектыг буцаах ёстой.
> Жишээ:
> - MResponse<TokenResponse>
> - MResponse<String>
> - MResponse<UserDto>
> - MResponse<List<OrderDto>>

## Дасгал 1

### Get token

1. application.yml файл дээрх `platform.core.crypto` хэсэгт байрлаж буй public key, private key
   болон salt тохиргоонуудыг service-н тохиргоо болох `m-demo-service` хэсэгт зарлаж өгнө.

2. DemoConfig.class дээр `m-demo-service` хэсэгт зарлаж өгсөн configuration binding хийж авна.
    - public key
    - private key
    - salt

3. Өгөгдсөн encrypted text-г RSAUtils.class-н decrypt method-г ашиглан private key болон salt
   ашиглан задлана.

``` curl
curl --location 'http://localhost:8088/task/1' \
--header 'Content-Type: application/json' \
--data '{"password":"LuaRZDiC+9QpFedSNDJGi17hVYDCRidavInaDrG2h/huZwuyOkwMJgvIBLCxuD9vsCsxlBOZYQ6lqyFq2a+cxnBhJcnCkN0X+V1UVUO6KUQ7Zxxyor8wEqcRLP/wOvs/ozhQ0tb/mnEeMz+fJslba5tHbPUni6iw0iKZhBu3F/rg+qesRpMqi+xZWhmObPrbyxCrEZvL/VU9GWeZGXOFqUY4+F8koB9MWxNKohdzpZdMPBntfDa8KX2ZVIjY3GSz0QXxdtjbYkz8lWFnGIwmmiUmCec0AwIYYCwGg3VAtmH2E3VZOJCKVunOUKjliunKRNLgrSyWNaj/OuhhhfdjlA=="}'
```

4. `pom.xml` файл дотор dependency injection хийсэн `demo-lib` library. 

   Maven related :
   ```xml
    <dependency>
        <groupId>mn.m</groupId>
        <artifactId>demo-lib</artifactId>
        <version>1.0.0</version>
        <scope>system</scope>
        <systemPath>${project.basedir}/src/main/java/com/example/lib/demo-lib-1.0.0.jar
        </systemPath>
    </dependency>
    ```
   Decrypt хийсэн password-г `demo-lib-1.0.0.jar` library-н `TokenService` class-н `get()` method-г
   дуудан TokenResponse буцаана.

## Дасгал 2

1. `RewardPointService.class` дээрх `calculatePoints` method-г review хийж бүх case-н дагуу unit
   test бичнэ үү. Бичсэн логикын алдааг олж засна уу.
   <br>
   <br>
   Context: Танай компани үйлчлүүлэгчид дараах зүйлс дээр үндэслэн гүйлгээнийхээ урамшууллын оноо
   авдаг loyalty системтэй.

    - Зарцуулсан дүн
    - Хэрэглэгчийн төрөл (NORMAL, SILVER, GOLD)
    - Амралтын өдрүүдэд урамшууллын үржигдэж ордог

   <br>

   Энэхүү үйлчилгээ нь нэг гүйлгээ тутамд урамшууллын оноог тооцдог.

2. **/task/2** controller-н body дээр validation бичих. Логик үйлдлийн дагуу
   `CalculatePointsRequest.class` model-н parameter-үүд дээр validation бичих. Мөн `date`
   parameter-н формат дараах форматын дагуу авна. `date - 2025-10-16`

```java
private BigDecimal amount;
private String type;
private LocalDate date; // 2025-10-16
```

3. Controller болон request/response зориулан Swagger/OpenAPI Documentation бичнэ үү.

    Шаардлагатай annotation-ны жагсаалт:
    <br>
    <br> 
    Controller-level Annotations:

    | Annotation                       | Purpose                                | Example                                                                                                                                        |
    | -------------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
    | `@Operation`                     | Describes the API operation (endpoint) | `@Operation(summary = "Calculate reward points", description = "Calculates points including weekend bonus")`                                   |
    | `@ApiResponse`                   | Describes possible responses           | `@ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = Result.class)))`             |
    | `@ApiResponses`                  | Container for multiple `@ApiResponse`  | `@ApiResponses({ @ApiResponse(responseCode = "200", ...), @ApiResponse(responseCode = "400", description = "Bad Request") })`                  |
    | `@RequestBody` (Swagger version) | Document request body                  | `@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(schema = @Schema(implementation = Request.class)))` |
    | `@Tag`                           | Group APIs by tag (module)             | `@Tag(name = "Reward Points", description = "Operations about reward points")`                                                                 |
    <br> 
    Request/Response Class Annotations:
   
    | Annotation       | Purpose                                | Example                                                                                  |
    | ---------------- | -------------------------------------- | ---------------------------------------------------------------------------------------- |
    | `@Schema`        | Describes a field or class for Swagger | `@Schema(description = "Transaction amount in MNT", example = "10000", required = true)` |
    | `@ArraySchema`   | Describes an array in request/response | `@ArraySchema(schema = @Schema(implementation = Item.class))`                            |
    | `@Hidden`        | Hide field or endpoint from Swagger    | `@Hidden`                                                                                |
    | `@ExampleObject` | Provide example values for fields      | `@Schema(description = "Customer type", example = "GOLD")`                               |
    <br>
    Field-level Validation Annotations (often used with Swagger):

    | Annotation       | Purpose                        | Example                                                                     |
    | ---------------- | ------------------------------ | --------------------------------------------------------------------------- |
    | `@NotNull`       | Field must not be null         | `@NotNull(message = "Customer type is required")`                           |
    | `@DecimalMin`    | Minimum value constraint       | `@DecimalMin(value = "0.01", message = "Amount must be greater than zero")` |
    | `@PastOrPresent` | Date must not be in the future | `@PastOrPresent(message = "Date cannot be in the future")`                  |


## Дасгал 3

### Third party integration

Монгол банкны ханшны мэдээлэл авах rest руу дуудан ханш хөрвүүлэх сервис хөгжүүлэх. Ханш нь Монгол
банкнаас өнөөдөр гаргасан ханш байна.

#### Ханшны мэдээлэл авах

``` curl
curl --location --request POST 'https://www.mongolbank.mn/en/currency-rates/data?startDate=2024-10-16&endDate=2025-10-16'
```

#### Хөгжүүлэх Rest endpoint

`GET /api/convert?to=USD&amount=100000`

#### Хүсэлтийн формат

``` text
1. amount - Мөнгөний хэмжээ төгрөгөөр
2. to - Хөрвүүлэх вальют (USD, JPY, etc...)
```

#### Буцаах формат

``` json
{
  "base": "MNT",
  "target": "USD",
  "rate": 3450.23,
  "amount": 100000,
  "converted": 28.99,
  "date": "2025-10-16"
}
```

