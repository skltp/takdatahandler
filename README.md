# Tak data handler

Syftet med takdatahandler är att underlätta för komponenter som behöver göra en behörighetskontroll eller hämta vägval från TAK datat inklusive trädklättring i HSA trädet och standardvägval/-behörighet.

Projektet består av tre delar.
1. Vagvalhandler - exponerar en metod för att hämta vägval från TAK datat med trädklättring och standardvägval.
2. Behorighethandler - exponerar en metod för att kontrollera behörighet i TAK datat med trädklättring och standardbehörighet.
3. Common - Gemensamma metoder som används av VagvalHandler och BehorighetHandler

## Java och byggning

Biblioteket kompileras med Java 25 som målversion och kräver därför Java 25
eller senare. Bygg och kör testerna genom att ställa in `JAVA_HOME` till en
JDK 25 och köra:

```shell
mvn clean verify -Ptest-coverage
```

Jenkins är konfigurerad att använda JDK 25 enligt `Jenkins.properties`.

Projektet använder Spring Framework 7.1.0, samma version som hanteras av
Spring Boot 4.2.0. Konsumerande applikationer kan själva styra
Spring-versionerna genom sin egen dependency management och bör testa
kompatibiliteten med TAK- och HSA-cache samt sina SOAP-integrationer.
TAK-cache 3.1.0-SNAPSHOT och HSA-cache 1.5.0-SNAPSHOT behöver finnas
tillgängliga i Maven-repot vid byggning. HSA-cache kan installeras lokalt
från sin utvecklingsgren med `mvn install` tills versionen har publicerats.
