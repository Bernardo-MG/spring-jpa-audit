## Installation

The initial version is a local snapshot. Build and install it with:

```sh
mvn install
```

Add the dependency to the consuming application:

```xml
<dependency>
   <groupId>com.bernardomg.framework</groupId>
   <artifactId>spring-jpa-audit</artifactId>
   <version>1.0.0-SNAPSHOT</version>
</dependency>
```

The existing application's Spring Boot JPA and Security starters are required.
