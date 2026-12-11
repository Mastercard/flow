<a id="v1.1.12"></a>
# [v1.1.12](https://github.com/Mastercard/flow/releases/tag/v1.1.12) - 2026-12-11

<!-- Release notes generated using configuration in .github/release.yml at v1.1.12 -->

## What's Changed
### Enhancements
* Make description filtering case-insensitive by [@vchaitanya](https://github.com/vchaitanya) in [#1472](https://github.com/Mastercard/flow/pull/1472)
* Add text summary of an execution report by [@vchaitanya](https://github.com/vchaitanya) in [#1495](https://github.com/Mastercard/flow/pull/1495)
* Add text inspector for the flows of a model by [@vchaitanya](https://github.com/vchaitanya) in [#1496](https://github.com/Mastercard/flow/pull/1496)

### Other Changes
* Remove WebDriverManager by [@vchaitanya](https://github.com/vchaitanya) in [#1473](https://github.com/Mastercard/flow/pull/1473)
* Avoid retaining FlowData payloads in report Writer by [@vchaitanya](https://github.com/vchaitanya) in [#1493](https://github.com/Mastercard/flow/pull/1493)
* Address Sonar maintainability findings in report-core by [@vchaitanya](https://github.com/vchaitanya) in [#1494](https://github.com/Mastercard/flow/pull/1494)

### Dependencies
<details>
  <summary>Details</summary>  

* Bump com.github.ekryd.sortpom:sortpom-maven-plugin from 3.0.1 to 4.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1411](https://github.com/Mastercard/flow/pull/1411)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.21.5 to 2.22.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1428](https://github.com/Mastercard/flow/pull/1428)
* Bump org.javassist:javassist from 3.32.0-GA to 3.33.0-GA by [@dependabot](https://github.com/dependabot)[bot] in [#1429](https://github.com/Mastercard/flow/pull/1429)
* Bump org.jline:jline-reader from 3.30.13 to 3.30.15 by [@dependabot](https://github.com/dependabot)[bot] in [#1442](https://github.com/Mastercard/flow/pull/1442)
* Bump actions/upload-artifact from 7.0.1 to 7.0.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1465](https://github.com/Mastercard/flow/pull/1465)
* Bump actions/setup-node from 6.4.0 to 7.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1466](https://github.com/Mastercard/flow/pull/1466)
* Bump dompurify from 3.1.4 to 3.5.1 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1487](https://github.com/Mastercard/flow/pull/1487)
* Bump brace-expansion from 1.1.11 to 1.1.22 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1491](https://github.com/Mastercard/flow/pull/1491)
* Bump github/codeql-action/upload-sarif from 4.37.4 to 4.39.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1481](https://github.com/Mastercard/flow/pull/1481)
* Bump serialize-javascript from 7.1.2 to 7.1.5 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1492](https://github.com/Mastercard/flow/pull/1492)
* Bump qs from 6.16.0 to 6.16.3 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1489](https://github.com/Mastercard/flow/pull/1489)
* Bump css-what from 8.0.0 to 8.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1488](https://github.com/Mastercard/flow/pull/1488)
* Bump org.mockito:mockito-core from 4.11.0 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1354](https://github.com/Mastercard/flow/pull/1354)
* Bump fast-uri from 3.1.8 to 3.1.9 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1484](https://github.com/Mastercard/flow/pull/1484)
</details>



**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.11...v1.1.12

[Changes][v1.1.12]


<a id="v1.1.11"></a>
# [v1.1.11](https://github.com/Mastercard/flow/releases/tag/v1.1.11) - 2026-10-13

<!-- Release notes generated using configuration in .github/release.yml at v1.1.11 -->

## What's Changed
### Enhancements
* Linear uniqueness checks by [@vchaitanya](https://github.com/vchaitanya) in [#1440](https://github.com/Mastercard/flow/pull/1440)
* Make reporting thread-safe by [@vchaitanya](https://github.com/vchaitanya) in [#1447](https://github.com/Mastercard/flow/pull/1447)
* Execute flows in parallel using junit configuration by [@vchaitanya](https://github.com/vchaitanya) in [#1448](https://github.com/Mastercard/flow/pull/1448)
* Optimize JUnit report index publication by [@vchaitanya](https://github.com/vchaitanya) in [#1450](https://github.com/Mastercard/flow/pull/1450)
* Update angular version to 22 by [@vchaitanya](https://github.com/vchaitanya) in [#1460](https://github.com/Mastercard/flow/pull/1460)
* Improve report UI performance and size by [@vchaitanya](https://github.com/vchaitanya) in [#1461](https://github.com/Mastercard/flow/pull/1461)

### Other changes
* test(report): stabilise model diff dragging by [@vchaitanya](https://github.com/vchaitanya) in [#1467](https://github.com/Mastercard/flow/pull/1467)
* test(report): await model diff state changes by [@vchaitanya](https://github.com/vchaitanya) in [#1469](https://github.com/Mastercard/flow/pull/1469)
* Pin Maven with the official wrapper by [@vchaitanya](https://github.com/vchaitanya) in [#1470](https://github.com/Mastercard/flow/pull/1470)
* Fix/pin maven wrapper 3.9.16 by [@vchaitanya](https://github.com/vchaitanya) in [#1471](https://github.com/Mastercard/flow/pull/1471)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.9...v1.1.11

[Changes][v1.1.11]


<a id="v1.1.9"></a>
# [v1.1.9](https://github.com/Mastercard/flow/releases/tag/v1.1.9) - 2026-09-24

<!-- Release notes generated using configuration in .github/release.yml at v1.1.9 -->

## What's Changed
### Enhancements
* External log integration in report by [@vchaitanya](https://github.com/vchaitanya) in [#987](https://github.com/Mastercard/flow/pull/987)
* Update java version to 17 by [@vchaitanya](https://github.com/vchaitanya) in [#1035](https://github.com/Mastercard/flow/pull/1035)
* Improve message-web text format [#596](https://github.com/Mastercard/flow/issues/596) by [@lezhdz98](https://github.com/lezhdz98) in [#1029](https://github.com/Mastercard/flow/pull/1029)
### Dependencies
<details>
  <summary>Details</summary> 

* Bump @babel/core from 7.25.2 to 7.25.7 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#952](https://github.com/Mastercard/flow/pull/952)
* Bump github/codeql-action from 3.26.9 to 3.26.11 by [@dependabot](https://github.com/dependabot)[bot] in [#954](https://github.com/Mastercard/flow/pull/954)
* Bump actions/cache from 4.0.2 to 4.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#955](https://github.com/Mastercard/flow/pull/955)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.10.0 to 3.10.1 by [@dependabot](https://github.com/dependabot)[bot] in [#956](https://github.com/Mastercard/flow/pull/956)
* Bump org.junit:junit-bom from 5.11.1 to 5.11.2 by [@dependabot](https://github.com/dependabot)[bot] in [#957](https://github.com/Mastercard/flow/pull/957)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.5.0 to 3.5.1 by [@dependabot](https://github.com/dependabot)[bot] in [#958](https://github.com/Mastercard/flow/pull/958)
* Bump actions/upload-artifact from 4.4.0 to 4.4.3 by [@dependabot](https://github.com/dependabot)[bot] in [#960](https://github.com/Mastercard/flow/pull/960)
* Bump actions/checkout from 4.2.0 to 4.2.1 by [@dependabot](https://github.com/dependabot)[bot] in [#961](https://github.com/Mastercard/flow/pull/961)
* Bump actions/cache from 4.1.0 to 4.1.1 by [@dependabot](https://github.com/dependabot)[bot] in [#962](https://github.com/Mastercard/flow/pull/962)
* Bump jasmine-core from 5.3.0 to 5.4.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#964](https://github.com/Mastercard/flow/pull/964)
* Bump @babel/core from 7.25.7 to 7.25.8 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#965](https://github.com/Mastercard/flow/pull/965)
* Bump github/codeql-action from 3.26.11 to 3.26.12 by [@dependabot](https://github.com/dependabot)[bot] in [#963](https://github.com/Mastercard/flow/pull/963)
* Bump @types/node from 22.7.4 to 22.7.5 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#966](https://github.com/Mastercard/flow/pull/966)
* Bump github/codeql-action from 3.26.12 to 3.26.13 by [@dependabot](https://github.com/dependabot)[bot] in [#972](https://github.com/Mastercard/flow/pull/972)
* Bump @types/node from 22.7.5 to 22.7.7 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#970](https://github.com/Mastercard/flow/pull/970)
* Bump rhysd/changelog-from-release from 3.7.2 to 3.8.0 by [@dependabot](https://github.com/dependabot)[bot] in [#971](https://github.com/Mastercard/flow/pull/971)
* Bump tslib from 2.7.0 to 2.8.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#969](https://github.com/Mastercard/flow/pull/969)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.4.1 to 3.5.0 by [@dependabot](https://github.com/dependabot)[bot] in [#977](https://github.com/Mastercard/flow/pull/977)
* Bump org.junit:junit-bom from 5.11.2 to 5.11.3 by [@dependabot](https://github.com/dependabot)[bot] in [#978](https://github.com/Mastercard/flow/pull/978)
* Bump actions/setup-node from 4.0.4 to 4.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#979](https://github.com/Mastercard/flow/pull/979)
* Bump actions/checkout from 4.2.1 to 4.2.2 by [@dependabot](https://github.com/dependabot)[bot] in [#980](https://github.com/Mastercard/flow/pull/980)
* Bump actions/cache from 4.1.1 to 4.1.2 by [@dependabot](https://github.com/dependabot)[bot] in [#981](https://github.com/Mastercard/flow/pull/981)
* Bump @types/node from 22.7.7 to 22.8.1 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#984](https://github.com/Mastercard/flow/pull/984)
* Bump @babel/core from 7.25.8 to 7.26.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#985](https://github.com/Mastercard/flow/pull/985)
* Bump actions/setup-java from 4.4.0 to 4.5.0 by [@dependabot](https://github.com/dependabot)[bot] in [#982](https://github.com/Mastercard/flow/pull/982)
* Bump github/codeql-action from 3.26.13 to 3.27.0 by [@dependabot](https://github.com/dependabot)[bot] in [#983](https://github.com/Mastercard/flow/pull/983)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.10.1 to 3.11.1 by [@dependabot](https://github.com/dependabot)[bot] in [#993](https://github.com/Mastercard/flow/pull/993)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.18.0 to 2.18.1 by [@dependabot](https://github.com/dependabot)[bot] in [#992](https://github.com/Mastercard/flow/pull/992)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.5.1 to 3.5.2 by [@dependabot](https://github.com/dependabot)[bot] in [#991](https://github.com/Mastercard/flow/pull/991)
* Bump @types/node from 22.8.1 to 22.8.7 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#989](https://github.com/Mastercard/flow/pull/989)
* Bump tslib from 2.8.0 to 2.8.1 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#988](https://github.com/Mastercard/flow/pull/988)
* Bump org.pitest:pitest-maven from 1.17.0 to 1.17.1 by [@dependabot](https://github.com/dependabot)[bot] in [#994](https://github.com/Mastercard/flow/pull/994)
* Bump github/codeql-action from 3.27.0 to 3.27.1 by [@dependabot](https://github.com/dependabot)[bot] in [#996](https://github.com/Mastercard/flow/pull/996)
* Bump @types/node from 22.8.7 to 22.9.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#995](https://github.com/Mastercard/flow/pull/995)
* Bump cookie, express and socket.io in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#997](https://github.com/Mastercard/flow/pull/997)
* Bump github/codeql-action from 3.27.1 to 3.27.4 by [@dependabot](https://github.com/dependabot)[bot] in [#998](https://github.com/Mastercard/flow/pull/998)
* Bump @types/node from 22.9.0 to 22.9.3 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1003](https://github.com/Mastercard/flow/pull/1003)
* Bump github/codeql-action from 3.27.4 to 3.27.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1001](https://github.com/Mastercard/flow/pull/1001)
* Bump io.github.java-diff-utils:java-diff-utils from 4.12 to 4.15 by [@dependabot](https://github.com/dependabot)[bot] in [#1000](https://github.com/Mastercard/flow/pull/1000)
* Bump @types/jasmine from 5.1.4 to 5.1.5 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1005](https://github.com/Mastercard/flow/pull/1005)
* Bump org.pitest:pitest-maven from 1.17.1 to 1.17.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1010](https://github.com/Mastercard/flow/pull/1010)
* Bump github/codeql-action from 3.27.5 to 3.27.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1021](https://github.com/Mastercard/flow/pull/1021)
* Bump @types/node from 22.9.3 to 22.10.2 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1018](https://github.com/Mastercard/flow/pull/1018)
* Bump jasmine-core from 5.4.0 to 5.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1017](https://github.com/Mastercard/flow/pull/1017)
* Bump actions/cache from 4.1.2 to 4.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1015](https://github.com/Mastercard/flow/pull/1015)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.18.1 to 2.18.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1009](https://github.com/Mastercard/flow/pull/1009)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.11.1 to 3.11.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1012](https://github.com/Mastercard/flow/pull/1012)
* Bump rhysd/changelog-from-release from 3.8.0 to 3.8.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1014](https://github.com/Mastercard/flow/pull/1014)
* Bump actions/upload-artifact from 4.4.3 to 4.5.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1026](https://github.com/Mastercard/flow/pull/1026)
* Bump github/codeql-action from 3.27.9 to 3.28.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1025](https://github.com/Mastercard/flow/pull/1025)
* Bump actions/setup-java from 4.5.0 to 4.6.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1024](https://github.com/Mastercard/flow/pull/1024)
* Bump org.pitest:pitest-maven from 1.17.2 to 1.17.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1023](https://github.com/Mastercard/flow/pull/1023)
* Bump org.junit:junit-bom from 5.11.3 to 5.11.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1022](https://github.com/Mastercard/flow/pull/1022)
* Bump @types/node from 22.10.2 to 22.10.5 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1028](https://github.com/Mastercard/flow/pull/1028)
* Bump github/codeql-action from 3.28.0 to 3.28.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1032](https://github.com/Mastercard/flow/pull/1032)
* Bump actions/upload-artifact from 4.5.0 to 4.6.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1031](https://github.com/Mastercard/flow/pull/1031)
* Bump org.pitest:pitest-maven from 1.17.3 to 1.17.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1034](https://github.com/Mastercard/flow/pull/1034)
* Bump stefanzweifel/git-auto-commit-action from 5.0.1 to 5.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1030](https://github.com/Mastercard/flow/pull/1030)
* Bump @types/node from 22.10.5 to 22.10.7 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1038](https://github.com/Mastercard/flow/pull/1038)
* Bump katex from 0.16.10 to 0.16.21 in /report/report-ng by [@dependabot](https://github.com/dependabot)[bot] in [#1036](https://github.com/Mastercard/flow/pull/1036)
* Bump github/codeql-action from 3.28.1 to 3.28.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1039](https://github.com/Mastercard/flow/pull/1039)
* Bump github/codeql-action from 3.28.5 to 3.28.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1048](https://github.com/Mastercard/flow/pull/1048)
* Bump actions/setup-java from 4.6.0 to 4.7.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1047](https://github.com/Mastercard/flow/pull/1047)
* Bump actions/setup-node from 4.1.0 to 4.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1046](https://github.com/Mastercard/flow/pull/1046)
* Bump org.pitest:pitest-maven from 1.17.4 to 1.18.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1051](https://github.com/Mastercard/flow/pull/1051)
* Bump github/codeql-action from 3.28.8 to 3.28.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1050](https://github.com/Mastercard/flow/pull/1050)
* Bump io.github.bonigarcia:webdrivermanager from 5.9.2 to 5.9.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1060](https://github.com/Mastercard/flow/pull/1060)
* Bump org.pitest:pitest-maven from 1.18.0 to 1.18.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1059](https://github.com/Mastercard/flow/pull/1059)
* Bump org.pitest:pitest-maven from 1.18.1 to 1.18.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1068](https://github.com/Mastercard/flow/pull/1068)
* Bump github/codeql-action from 3.28.9 to 3.28.10 by [@dependabot](https://github.com/dependabot)[bot] in [#1069](https://github.com/Mastercard/flow/pull/1069)
* Bump actions/upload-artifact from 4.6.0 to 4.6.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1070](https://github.com/Mastercard/flow/pull/1070)
* Bump ossf/scorecard-action from 2.4.0 to 2.4.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1071](https://github.com/Mastercard/flow/pull/1071)
* Bump actions/cache from 4.2.0 to 4.2.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1072](https://github.com/Mastercard/flow/pull/1072)
* Bump org.apache.maven.plugins:maven-compiler-plugin from 3.13.0 to 3.14.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1066](https://github.com/Mastercard/flow/pull/1066)
* Bump actions/download-artifact from 4.1.8 to 4.1.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1078](https://github.com/Mastercard/flow/pull/1078)
* Bump rhysd/changelog-from-release from 3.8.1 to 3.9.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1079](https://github.com/Mastercard/flow/pull/1079)
* Bump actions/cache from 4.2.1 to 4.2.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1080](https://github.com/Mastercard/flow/pull/1080)
* Bump org.apache.maven.plugins:maven-deploy-plugin from 3.1.3 to 3.1.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1081](https://github.com/Mastercard/flow/pull/1081)
* Bump org.slf4j:slf4j-simple from 2.0.16 to 2.0.17 by [@dependabot](https://github.com/dependabot)[bot] in [#1082](https://github.com/Mastercard/flow/pull/1082)
* Bump org.pitest:pitest-junit5-plugin from 1.2.1 to 1.2.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1083](https://github.com/Mastercard/flow/pull/1083)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.18.2 to 2.18.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1084](https://github.com/Mastercard/flow/pull/1084)
* Bump github/codeql-action from 3.28.10 to 3.28.11 by [@dependabot](https://github.com/dependabot)[bot] in [#1090](https://github.com/Mastercard/flow/pull/1090)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.5.2 to 3.5.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1116](https://github.com/Mastercard/flow/pull/1116)
* Bump org.jacoco:jacoco-maven-plugin from 0.8.12 to 0.8.13 by [@dependabot](https://github.com/dependabot)[bot] in [#1133](https://github.com/Mastercard/flow/pull/1133)
* Bump io.github.bonigarcia:webdrivermanager from 5.9.3 to 6.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1132](https://github.com/Mastercard/flow/pull/1132)
* Bump actions/setup-java from 4.7.0 to 4.7.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1140](https://github.com/Mastercard/flow/pull/1140)
* Bump github/codeql-action from 3.28.11 to 3.28.15 by [@dependabot](https://github.com/dependabot)[bot] in [#1141](https://github.com/Mastercard/flow/pull/1141)
* Bump org.pitest:pitest-maven from 1.18.2 to 1.19.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1142](https://github.com/Mastercard/flow/pull/1142)
* Bump org.junit:junit-bom from 5.11.4 to 5.12.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1143](https://github.com/Mastercard/flow/pull/1143)
* Bump stefanzweifel/git-auto-commit-action from 5.1.0 to 5.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1151](https://github.com/Mastercard/flow/pull/1151)
* Bump actions/setup-node from 4.2.0 to 4.4.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1150](https://github.com/Mastercard/flow/pull/1150)
* Bump info.picocli:picocli from 4.7.6 to 4.7.7 by [@dependabot](https://github.com/dependabot)[bot] in [#1149](https://github.com/Mastercard/flow/pull/1149)
* Bump actions/download-artifact from 4.1.9 to 4.3.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1160](https://github.com/Mastercard/flow/pull/1160)
* Bump github/codeql-action from 3.28.15 to 3.28.16 by [@dependabot](https://github.com/dependabot)[bot] in [#1159](https://github.com/Mastercard/flow/pull/1159)
* Bump io.github.bonigarcia:webdrivermanager from 6.0.1 to 6.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1158](https://github.com/Mastercard/flow/pull/1158)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.18.3 to 2.19.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1157](https://github.com/Mastercard/flow/pull/1157)
* Bump github/codeql-action from 3.28.16 to 3.28.17 by [@dependabot](https://github.com/dependabot)[bot] in [#1161](https://github.com/Mastercard/flow/pull/1161)
* Bump org.pitest:pitest-maven from 1.19.1 to 1.19.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1168](https://github.com/Mastercard/flow/pull/1168)
* Bump jline.version from 3.29.0 to 3.30.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1169](https://github.com/Mastercard/flow/pull/1169)
* Bump github/codeql-action from 3.28.17 to 3.28.18 by [@dependabot](https://github.com/dependabot)[bot] in [#1170](https://github.com/Mastercard/flow/pull/1170)
* Bump org.pitest:pitest-maven from 1.19.3 to 1.19.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1172](https://github.com/Mastercard/flow/pull/1172)
* Bump org.pitest:pitest-junit5-plugin from 1.2.2 to 1.2.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1171](https://github.com/Mastercard/flow/pull/1171)
* Bump jline.version from 3.30.1 to 3.30.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1174](https://github.com/Mastercard/flow/pull/1174)
* Bump ossf/scorecard-action from 2.4.1 to 2.4.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1178](https://github.com/Mastercard/flow/pull/1178)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.5.0 to 3.5.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1177](https://github.com/Mastercard/flow/pull/1177)
* Bump jline.version from 3.30.3 to 3.30.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1176](https://github.com/Mastercard/flow/pull/1176)
* Bump org.junit:junit-bom from 5.12.2 to 5.13.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1175](https://github.com/Mastercard/flow/pull/1175)
* Bump github/codeql-action from 3.28.18 to 3.28.19 by [@dependabot](https://github.com/dependabot)[bot] in [#1182](https://github.com/Mastercard/flow/pull/1182)
* Bump org.junit:junit-bom from 5.13.0 to 5.13.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1181](https://github.com/Mastercard/flow/pull/1181)
* Bump org.pitest:pitest-maven from 1.19.4 to 1.19.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1180](https://github.com/Mastercard/flow/pull/1180)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.19.0 to 2.19.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1183](https://github.com/Mastercard/flow/pull/1183)
* Bump stefanzweifel/git-auto-commit-action from 5.2.0 to 6.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1184](https://github.com/Mastercard/flow/pull/1184)
* Bump github/codeql-action from 3.28.19 to 3.29.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1185](https://github.com/Mastercard/flow/pull/1185)
* Bump org.pitest:pitest-maven from 1.19.5 to 1.20.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1187](https://github.com/Mastercard/flow/pull/1187)
* Bump github/codeql-action from 3.29.0 to 3.29.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1190](https://github.com/Mastercard/flow/pull/1190)
* Bump org.junit:junit-bom from 5.13.1 to 5.13.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1189](https://github.com/Mastercard/flow/pull/1189)
* Bump github/codeql-action from 3.29.1 to 3.29.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1194](https://github.com/Mastercard/flow/pull/1194)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.5.0 to 3.6.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1193](https://github.com/Mastercard/flow/pull/1193)
* Bump org.junit:junit-bom from 5.13.2 to 5.13.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1192](https://github.com/Mastercard/flow/pull/1192)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.7 to 3.2.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1191](https://github.com/Mastercard/flow/pull/1191)
* Bump io.github.java-diff-utils:java-diff-utils from 4.15 to 4.16 by [@dependabot](https://github.com/dependabot)[bot] in [#1197](https://github.com/Mastercard/flow/pull/1197)
* Bump io.github.bonigarcia:webdrivermanager from 6.1.0 to 6.1.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1196](https://github.com/Mastercard/flow/pull/1196)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.19.1 to 2.19.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1202](https://github.com/Mastercard/flow/pull/1202)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.6.0 to 3.6.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1201](https://github.com/Mastercard/flow/pull/1201)
* Bump io.github.bonigarcia:webdrivermanager from 6.1.1 to 6.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1200](https://github.com/Mastercard/flow/pull/1200)
* Bump github/codeql-action from 3.29.2 to 3.29.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1204](https://github.com/Mastercard/flow/pull/1204)
* Bump org.junit:junit-bom from 5.13.3 to 5.13.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1203](https://github.com/Mastercard/flow/pull/1203)
* Bump org.pitest:pitest-maven from 1.20.0 to 1.20.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1206](https://github.com/Mastercard/flow/pull/1206)
* Bump github/codeql-action from 3.29.4 to 3.29.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1205](https://github.com/Mastercard/flow/pull/1205)
* Bump jline.version from 3.30.4 to 3.30.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1210](https://github.com/Mastercard/flow/pull/1210)
* Bump actions/download-artifact from 4.3.0 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1209](https://github.com/Mastercard/flow/pull/1209)
* Bump actions/cache from 4.2.2 to 4.2.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1208](https://github.com/Mastercard/flow/pull/1208)
* Bump github/codeql-action from 3.29.7 to 3.29.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1207](https://github.com/Mastercard/flow/pull/1207)
* Bump actions/checkout from 4.2.2 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1215](https://github.com/Mastercard/flow/pull/1215)
* Bump github/codeql-action from 3.29.8 to 3.29.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1214](https://github.com/Mastercard/flow/pull/1214)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.11.2 to 3.11.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1212](https://github.com/Mastercard/flow/pull/1212)
* Bump github/codeql-action from 3.29.9 to 3.29.11 by [@dependabot](https://github.com/dependabot)[bot] in [#1219](https://github.com/Mastercard/flow/pull/1219)
* Bump actions/setup-java from 4.7.1 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1218](https://github.com/Mastercard/flow/pull/1218)
* Bump org.pitest:pitest-maven from 1.20.1 to 1.20.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1217](https://github.com/Mastercard/flow/pull/1217)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.19.2 to 2.20.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1220](https://github.com/Mastercard/flow/pull/1220)
* Bump actions/setup-node from 4.4.0 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1223](https://github.com/Mastercard/flow/pull/1223)
* Bump github/codeql-action from 3.29.11 to 3.30.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1222](https://github.com/Mastercard/flow/pull/1222)
* Bump io.github.bonigarcia:webdrivermanager from 6.2.0 to 6.3.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1221](https://github.com/Mastercard/flow/pull/1221)
* Bump github/codeql-action from 3.30.1 to 3.30.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1228](https://github.com/Mastercard/flow/pull/1228)
* Bump io.github.bonigarcia:webdrivermanager from 6.3.1 to 6.3.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1226](https://github.com/Mastercard/flow/pull/1226)
* Bump jline.version from 3.30.5 to 3.30.6 by [@dependabot](https://github.com/dependabot)[bot] in [#1225](https://github.com/Mastercard/flow/pull/1225)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.6.0 to 3.6.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1224](https://github.com/Mastercard/flow/pull/1224)
* Bump org.pitest:pitest-maven from 1.20.2 to 1.20.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1230](https://github.com/Mastercard/flow/pull/1230)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.11.3 to 3.12.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1229](https://github.com/Mastercard/flow/pull/1229)
* Bump github/codeql-action from 3.30.3 to 3.30.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1236](https://github.com/Mastercard/flow/pull/1236)
* Bump actions/cache from 4.2.4 to 4.3.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1235](https://github.com/Mastercard/flow/pull/1235)
* Bump com.h2database:h2 from 2.2.224 to 2.4.240 by [@dependabot](https://github.com/dependabot)[bot] in [#1234](https://github.com/Mastercard/flow/pull/1234)
* Bump org.apache.maven.plugins:maven-compiler-plugin from 3.14.0 to 3.14.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1233](https://github.com/Mastercard/flow/pull/1233)
* Bump com.github.eirslett:frontend-maven-plugin from 1.15.1 to 1.15.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1232](https://github.com/Mastercard/flow/pull/1232)
* Bump ossf/scorecard-action from 2.4.2 to 2.4.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1242](https://github.com/Mastercard/flow/pull/1242)
* Bump github/codeql-action from 3.30.5 to 3.30.6 by [@dependabot](https://github.com/dependabot)[bot] in [#1241](https://github.com/Mastercard/flow/pull/1241)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.6.1 to 3.6.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1240](https://github.com/Mastercard/flow/pull/1240)
* Bump org.junit:junit-bom from 5.13.4 to 6.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1239](https://github.com/Mastercard/flow/pull/1239)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.5.1 to 3.6.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1238](https://github.com/Mastercard/flow/pull/1238)
* Bump org.pitest:pitest-maven from 1.20.3 to 1.20.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1237](https://github.com/Mastercard/flow/pull/1237)
* Bump stefanzweifel/git-auto-commit-action from 6.0.1 to 7.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1246](https://github.com/Mastercard/flow/pull/1246)
* Bump github/codeql-action from 3.30.6 to 4.30.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1245](https://github.com/Mastercard/flow/pull/1245)
* Bump org.jacoco:jacoco-maven-plugin from 0.8.13 to 0.8.14 by [@dependabot](https://github.com/dependabot)[bot] in [#1244](https://github.com/Mastercard/flow/pull/1244)
* Bump org.pitest:pitest-maven from 1.20.4 to 1.21.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1243](https://github.com/Mastercard/flow/pull/1243)
* Bump rhysd/changelog-from-release from 3.9.0 to 3.9.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1250](https://github.com/Mastercard/flow/pull/1250)
* Bump github/codeql-action from 4.30.8 to 4.30.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1249](https://github.com/Mastercard/flow/pull/1249)
* Bump actions/setup-node from 5.0.0 to 6.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1248](https://github.com/Mastercard/flow/pull/1248)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.6.1 to 3.6.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1247](https://github.com/Mastercard/flow/pull/1247)
* Bump github/codeql-action from 4.30.9 to 4.31.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1255](https://github.com/Mastercard/flow/pull/1255)
* Bump actions/upload-artifact from 4.6.1 to 5.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1254](https://github.com/Mastercard/flow/pull/1254)
* Bump actions/download-artifact from 5.0.0 to 6.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1253](https://github.com/Mastercard/flow/pull/1253)
* Bump org.apache.maven.plugins:maven-antrun-plugin from 3.1.0 to 3.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1252](https://github.com/Mastercard/flow/pull/1252)
* Bump github/codeql-action from 4.31.0 to 4.31.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1258](https://github.com/Mastercard/flow/pull/1258)
* Bump org.junit:junit-bom from 6.0.0 to 6.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1257](https://github.com/Mastercard/flow/pull/1257)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.20.0 to 2.20.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1256](https://github.com/Mastercard/flow/pull/1256)
* Bump org.apache.maven.plugins:maven-release-plugin from 3.1.1 to 3.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1261](https://github.com/Mastercard/flow/pull/1261)
* Bump org.pitest:pitest-maven from 1.21.0 to 1.21.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1260](https://github.com/Mastercard/flow/pull/1260)
* Bump io.github.bonigarcia:webdrivermanager from 6.3.2 to 6.3.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1259](https://github.com/Mastercard/flow/pull/1259)
* Bump actions/checkout from 5.0.0 to 6.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1267](https://github.com/Mastercard/flow/pull/1267)
* Bump org.pitest:pitest-maven from 1.21.1 to 1.22.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1264](https://github.com/Mastercard/flow/pull/1264)
* Bump github/codeql-action from 4.31.2 to 4.31.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1266](https://github.com/Mastercard/flow/pull/1266)
* Bump org.apache.maven.plugins:maven-source-plugin from 3.3.1 to 3.4.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1272](https://github.com/Mastercard/flow/pull/1272)
* Bump org.apache.maven.plugins:maven-resources-plugin from 3.3.1 to 3.4.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1271](https://github.com/Mastercard/flow/pull/1271)
* Bump org.apache.maven.plugins:maven-release-plugin from 3.2.0 to 3.3.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1273](https://github.com/Mastercard/flow/pull/1273)
* Bump actions/checkout from 6.0.0 to 6.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1274](https://github.com/Mastercard/flow/pull/1274)
* Bump actions/setup-java from 5.0.0 to 5.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1275](https://github.com/Mastercard/flow/pull/1275)
* Bump github/codeql-action from 4.31.5 to 4.31.7 by [@dependabot](https://github.com/dependabot)[bot] in [#1276](https://github.com/Mastercard/flow/pull/1276)
* Bump actions/setup-node from 6.0.0 to 6.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1277](https://github.com/Mastercard/flow/pull/1277)
* Bump github/codeql-action from 4.31.7 to 4.31.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1282](https://github.com/Mastercard/flow/pull/1282)
* Bump actions/upload-artifact from 5.0.0 to 6.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1281](https://github.com/Mastercard/flow/pull/1281)
* Bump actions/download-artifact from 6.0.0 to 7.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1280](https://github.com/Mastercard/flow/pull/1280)
* Bump actions/cache from 4.3.0 to 5.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1279](https://github.com/Mastercard/flow/pull/1279)
* Bump org.apache.maven.plugins:maven-release-plugin from 3.3.0 to 3.3.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1278](https://github.com/Mastercard/flow/pull/1278)
* Bump github/codeql-action from 4.31.8 to 4.31.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1286](https://github.com/Mastercard/flow/pull/1286)
* Bump stefanzweifel/git-auto-commit-action from 7.0.0 to 7.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1285](https://github.com/Mastercard/flow/pull/1285)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.6.2 to 3.6.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1284](https://github.com/Mastercard/flow/pull/1284)
* Bump com.github.eirslett:frontend-maven-plugin from 1.15.4 to 2.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1283](https://github.com/Mastercard/flow/pull/1283)
* Bump org.junit:junit-bom from 6.0.1 to 6.0.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1289](https://github.com/Mastercard/flow/pull/1289)
* Bump actions/cache from 5.0.1 to 5.0.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1295](https://github.com/Mastercard/flow/pull/1295)
* Bump github/codeql-action from 4.31.9 to 4.31.10 by [@dependabot](https://github.com/dependabot)[bot] in [#1296](https://github.com/Mastercard/flow/pull/1296)
* Bump actions/setup-node from 6.1.0 to 6.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1294](https://github.com/Mastercard/flow/pull/1294)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.20.1 to 2.21.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1293](https://github.com/Mastercard/flow/pull/1293)
* Bump github/codeql-action from 4.31.10 to 4.31.11 by [@dependabot](https://github.com/dependabot)[bot] in [#1304](https://github.com/Mastercard/flow/pull/1304)
* Bump actions/setup-java from 5.1.0 to 5.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1303](https://github.com/Mastercard/flow/pull/1303)
* Bump actions/checkout from 6.0.1 to 6.0.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1302](https://github.com/Mastercard/flow/pull/1302)
* Bump github/codeql-action from 4.31.11 to 4.32.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1312](https://github.com/Mastercard/flow/pull/1312)
* Bump actions/cache from 5.0.2 to 5.0.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1311](https://github.com/Mastercard/flow/pull/1311)
* Bump org.pitest:pitest-maven from 1.22.0 to 1.22.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1310](https://github.com/Mastercard/flow/pull/1310)
* Bump org.apache.maven.plugins:maven-compiler-plugin from 3.14.1 to 3.15.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1306](https://github.com/Mastercard/flow/pull/1306)
* Bump actions/setup-node from 6.2.0 to 6.3.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1329](https://github.com/Mastercard/flow/pull/1329)
* Bump github/codeql-action from 4.32.2 to 4.32.6 by [@dependabot](https://github.com/dependabot)[bot] in [#1328](https://github.com/Mastercard/flow/pull/1328)
* Bump org.apache.maven.plugins:maven-resources-plugin from 3.4.0 to 3.5.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1327](https://github.com/Mastercard/flow/pull/1327)
* Bump jline.version from 3.30.6 to 3.30.7 by [@dependabot](https://github.com/dependabot)[bot] in [#1326](https://github.com/Mastercard/flow/pull/1326)
* Bump actions/download-artifact from 7.0.0 to 8.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1322](https://github.com/Mastercard/flow/pull/1322)
* Bump actions/upload-artifact from 6.0.0 to 7.0.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1321](https://github.com/Mastercard/flow/pull/1321)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.21.0 to 2.21.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1320](https://github.com/Mastercard/flow/pull/1320)
* Bump org.junit:junit-bom from 6.0.2 to 6.0.3 by [@dependabot](https://github.com/dependabot)[bot] in [#1314](https://github.com/Mastercard/flow/pull/1314)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.21.1 to 2.21.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1344](https://github.com/Mastercard/flow/pull/1344)
* Bump actions/cache from 5.0.3 to 5.0.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1343](https://github.com/Mastercard/flow/pull/1343)
* Bump jline.version from 3.30.7 to 3.30.9 by [@dependabot](https://github.com/dependabot)[bot] in [#1342](https://github.com/Mastercard/flow/pull/1342)
* Bump github/codeql-action from 4.32.6 to 4.34.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1341](https://github.com/Mastercard/flow/pull/1341)
* Bump jtalk/url-health-check-action from 4 to 5 by [@dependabot](https://github.com/dependabot)[bot] in [#1339](https://github.com/Mastercard/flow/pull/1339)
* Bump org.pitest:pitest-maven from 1.22.1 to 1.23.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1340](https://github.com/Mastercard/flow/pull/1340)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.6.1 to 3.6.2 by [@dependabot](https://github.com/dependabot)[bot] in [#1336](https://github.com/Mastercard/flow/pull/1336)
* Bump actions/download-artifact from 8.0.0 to 8.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1334](https://github.com/Mastercard/flow/pull/1334)
* Bump actions/setup-node from 6.3.0 to 6.4.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1362](https://github.com/Mastercard/flow/pull/1362)
* Bump org.pitest:pitest-maven from 1.23.0 to 1.23.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1361](https://github.com/Mastercard/flow/pull/1361)
* Bump actions/cache from 5.0.4 to 5.0.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1358](https://github.com/Mastercard/flow/pull/1358)
* Bump org.javassist:javassist from 3.30.2-GA to 3.31.0-GA by [@dependabot](https://github.com/dependabot)[bot] in [#1357](https://github.com/Mastercard/flow/pull/1357)
* Bump actions/upload-artifact from 7.0.0 to 7.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1353](https://github.com/Mastercard/flow/pull/1353)
* Bump actions/setup-java from 5.2.0 to 5.4.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1389](https://github.com/Mastercard/flow/pull/1389)
* Bump actions/cache from 5.0.5 to 6.1.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1388](https://github.com/Mastercard/flow/pull/1388)
* Bump org.slf4j:slf4j-simple from 2.0.17 to 2.0.18 by [@dependabot](https://github.com/dependabot)[bot] in [#1373](https://github.com/Mastercard/flow/pull/1373)
* Bump jline.version from 3.30.9 to 3.30.13 by [@dependabot](https://github.com/dependabot)[bot] in [#1368](https://github.com/Mastercard/flow/pull/1368)
* Bump io.github.bonigarcia:webdrivermanager from 6.3.3 to 6.3.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1352](https://github.com/Mastercard/flow/pull/1352)
* Bump stefanzweifel/git-auto-commit-action from 7.1.0 to 7.2.0 by [@dependabot](https://github.com/dependabot)[bot] in [#1387](https://github.com/Mastercard/flow/pull/1387)
* Bump org.pitest:pitest-maven from 1.23.1 to 1.25.7 by [@dependabot](https://github.com/dependabot)[bot] in [#1397](https://github.com/Mastercard/flow/pull/1397)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.21.2 to 2.21.5 by [@dependabot](https://github.com/dependabot)[bot] in [#1392](https://github.com/Mastercard/flow/pull/1392)
* Bump ossf/scorecard-action from 2.4.3 to 2.4.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1407](https://github.com/Mastercard/flow/pull/1407)
* Bump com.github.eirslett:frontend-maven-plugin from 2.0.0 to 2.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1399](https://github.com/Mastercard/flow/pull/1399)
* Bump org.javassist:javassist from 3.31.0-GA to 3.32.0-GA by [@dependabot](https://github.com/dependabot)[bot] in [#1404](https://github.com/Mastercard/flow/pull/1404)
* Bump actions/checkout from 6.0.2 to 7.0.1 by [@dependabot](https://github.com/dependabot)[bot] in [#1405](https://github.com/Mastercard/flow/pull/1405)
* Bump org.jacoco:jacoco-maven-plugin from 0.8.14 to 0.8.15 by [@dependabot](https://github.com/dependabot)[bot] in [#1413](https://github.com/Mastercard/flow/pull/1413)
* Bump org.pitest:pitest-maven from 1.25.7 to 1.25.8 by [@dependabot](https://github.com/dependabot)[bot] in [#1414](https://github.com/Mastercard/flow/pull/1414)
* Bump github/codeql-action/upload-sarif from 4.34.1 to 4.37.4 by [@dependabot](https://github.com/dependabot)[bot] in [#1415](https://github.com/Mastercard/flow/pull/1415)
</details>

### Other Changes
* Disabling mysterious CI failures by [@therealryan](https://github.com/therealryan) in [#974](https://github.com/Mastercard/flow/pull/974)
* Add timezone to chrome driver for ModelDiffTest by [@vchaitanya](https://github.com/vchaitanya) in [#986](https://github.com/Mastercard/flow/pull/986)
* Jline compatibility fix [#976](https://github.com/Mastercard/flow/issues/976) by [@vchaitanya](https://github.com/vchaitanya) in [#1058](https://github.com/Mastercard/flow/pull/1058)
* Migrate publishing to Sonatype Central Portal by [@vchaitanya](https://github.com/vchaitanya) in [#1443](https://github.com/Mastercard/flow/pull/1443)
* Add Maven Central publishing workflow by [@vchaitanya](https://github.com/vchaitanya) in [#1444](https://github.com/Mastercard/flow/pull/1444)
* Add project names to published module POMs by [@vchaitanya](https://github.com/vchaitanya) in [#1446](https://github.com/Mastercard/flow/pull/1446)

## New Contributors
* [@lezhdz98](https://github.com/lezhdz98) made their first contribution in [#1029](https://github.com/Mastercard/flow/pull/1029)

**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.6...v1.1.9

[Changes][v1.1.9]


<a id="v1.1.6"></a>
# [v1.1.6](https://github.com/Mastercard/flow/releases/tag/v1.1.6) - 2024-10-03

<!-- Release notes generated using configuration in .github/release.yml at v1.1.6 -->

## What's Changed
### Enhancements
* Added byte array message type by [@therealryan](https://github.com/therealryan) in [#888](https://github.com/Mastercard/flow/pull/888)
* Dynamic container junit5 by [@vchaitanya](https://github.com/vchaitanya) in [#943](https://github.com/Mastercard/flow/pull/943)
* Model tagging check assertion inversion by [@vchaitanya](https://github.com/vchaitanya) in [#951](https://github.com/Mastercard/flow/pull/951)
### Dependencies

<details>
  <summary>Details</summary>

* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.2.5 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#845](https://github.com/Mastercard/flow/pull/845)
* Bump org.apache.maven.plugins:maven-release-plugin from 3.0.1 to 3.1.0 by [@dependabot](https://github.com/dependabot) in [#846](https://github.com/Mastercard/flow/pull/846)
* Bump actions/checkout from 4.1.6 to 4.1.7 by [@dependabot](https://github.com/dependabot) in [#847](https://github.com/Mastercard/flow/pull/847)
* Bump github/codeql-action from 3.25.8 to 3.25.10 by [@dependabot](https://github.com/dependabot) in [#848](https://github.com/Mastercard/flow/pull/848)
* Bump @types/node from 20.14.2 to 20.14.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#851](https://github.com/Mastercard/flow/pull/851)
* Bump ws, engine.io and socket.io-adapter in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#852](https://github.com/Mastercard/flow/pull/852)
* Bump github/codeql-action from 3.25.10 to 3.25.11 by [@dependabot](https://github.com/dependabot) in [#855](https://github.com/Mastercard/flow/pull/855)
* Bump @types/node from 20.14.8 to 20.14.9 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#858](https://github.com/Mastercard/flow/pull/858)
* Bump io.github.bonigarcia:webdrivermanager from 5.8.0 to 5.9.1 by [@dependabot](https://github.com/dependabot) in [#857](https://github.com/Mastercard/flow/pull/857)
* Bump org.junit:junit-bom from 5.10.2 to 5.10.3 by [@dependabot](https://github.com/dependabot) in [#856](https://github.com/Mastercard/flow/pull/856)
* Bump @types/node from 20.14.9 to 20.14.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#859](https://github.com/Mastercard/flow/pull/859)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.17.1 to 2.17.2 by [@dependabot](https://github.com/dependabot) in [#860](https://github.com/Mastercard/flow/pull/860)
* Bump actions/upload-artifact from 4.3.3 to 4.3.4 by [@dependabot](https://github.com/dependabot) in [#861](https://github.com/Mastercard/flow/pull/861)
* Bump actions/download-artifact from 4.1.7 to 4.1.8 by [@dependabot](https://github.com/dependabot) in [#862](https://github.com/Mastercard/flow/pull/862)
* Bump @babel/core from 7.24.7 to 7.24.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#863](https://github.com/Mastercard/flow/pull/863)
* Bump org.apache.maven.plugins:maven-release-plugin from 3.1.0 to 3.1.1 by [@dependabot](https://github.com/dependabot) in [#864](https://github.com/Mastercard/flow/pull/864)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.3.0 to 3.3.1 by [@dependabot](https://github.com/dependabot) in [#865](https://github.com/Mastercard/flow/pull/865)
* Bump github/codeql-action from 3.25.11 to 3.25.12 by [@dependabot](https://github.com/dependabot) in [#866](https://github.com/Mastercard/flow/pull/866)
* Bump actions/setup-node from 4.0.2 to 4.0.3 by [@dependabot](https://github.com/dependabot) in [#867](https://github.com/Mastercard/flow/pull/867)
* Bump @babel/core from 7.24.8 to 7.24.9 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#876](https://github.com/Mastercard/flow/pull/876)
* Bump zone.js from 0.14.7 to 0.14.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#875](https://github.com/Mastercard/flow/pull/875)
* Bump @types/node from 20.14.10 to 20.14.11 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#874](https://github.com/Mastercard/flow/pull/874)
* Bump github/codeql-action from 3.25.12 to 3.25.13 by [@dependabot](https://github.com/dependabot) in [#872](https://github.com/Mastercard/flow/pull/872)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.7.0 to 3.8.0 by [@dependabot](https://github.com/dependabot) in [#869](https://github.com/Mastercard/flow/pull/869)
* Bump jasmine-core from 5.1.2 to 5.2.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#873](https://github.com/Mastercard/flow/pull/873)
* Bump ossf/scorecard-action from 2.3.3 to 2.4.0 by [@dependabot](https://github.com/dependabot) in [#877](https://github.com/Mastercard/flow/pull/877)
* Bump github/codeql-action from 3.25.13 to 3.25.15 by [@dependabot](https://github.com/dependabot) in [#878](https://github.com/Mastercard/flow/pull/878)
* Bump @types/node from 20.14.11 to 22.0.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#879](https://github.com/Mastercard/flow/pull/879)
* Bump io.github.bonigarcia:webdrivermanager from 5.9.1 to 5.9.2 by [@dependabot](https://github.com/dependabot) in [#880](https://github.com/Mastercard/flow/pull/880)
* Bump actions/upload-artifact from 4.3.4 to 4.3.5 by [@dependabot](https://github.com/dependabot) in [#883](https://github.com/Mastercard/flow/pull/883)
* Bump karma from 6.4.3 to 6.4.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#884](https://github.com/Mastercard/flow/pull/884)
* Bump @babel/core from 7.24.9 to 7.25.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#885](https://github.com/Mastercard/flow/pull/885)
* Bump @types/node from 22.0.0 to 22.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#886](https://github.com/Mastercard/flow/pull/886)
* Bump zone.js from 0.14.8 to 0.14.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#889](https://github.com/Mastercard/flow/pull/889)
* Bump @types/node from 22.1.0 to 22.2.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#890](https://github.com/Mastercard/flow/pull/890)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.3.0 to 3.4.0 by [@dependabot](https://github.com/dependabot) in [#891](https://github.com/Mastercard/flow/pull/891)
* Bump org.slf4j:slf4j-simple from 2.0.13 to 2.0.16 by [@dependabot](https://github.com/dependabot) in [#892](https://github.com/Mastercard/flow/pull/892)
* Bump actions/upload-artifact from 4.3.5 to 4.3.6 by [@dependabot](https://github.com/dependabot) in [#894](https://github.com/Mastercard/flow/pull/894)
* Bump github/codeql-action from 3.25.15 to 3.26.0 by [@dependabot](https://github.com/dependabot) in [#893](https://github.com/Mastercard/flow/pull/893)
* Bump actions/setup-java from 4.2.1 to 4.2.2 by [@dependabot](https://github.com/dependabot) in [#895](https://github.com/Mastercard/flow/pull/895)
* Bump org.junit:junit-bom from 5.10.3 to 5.11.0 by [@dependabot](https://github.com/dependabot) in [#897](https://github.com/Mastercard/flow/pull/897)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.4 to 3.2.5 by [@dependabot](https://github.com/dependabot) in [#898](https://github.com/Mastercard/flow/pull/898)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.4.0 to 3.4.1 by [@dependabot](https://github.com/dependabot) in [#900](https://github.com/Mastercard/flow/pull/900)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.3.1 to 3.4.0 by [@dependabot](https://github.com/dependabot) in [#901](https://github.com/Mastercard/flow/pull/901)
* Bump github/codeql-action from 3.26.0 to 3.26.2 by [@dependabot](https://github.com/dependabot) in [#902](https://github.com/Mastercard/flow/pull/902)
* Bump @types/node from 22.2.0 to 22.4.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#903](https://github.com/Mastercard/flow/pull/903)
* Bump github/codeql-action from 3.26.2 to 3.26.5 by [@dependabot](https://github.com/dependabot) in [#905](https://github.com/Mastercard/flow/pull/905)
* Bump org.apache.maven.plugins:maven-deploy-plugin from 3.1.2 to 3.1.3 by [@dependabot](https://github.com/dependabot) in [#906](https://github.com/Mastercard/flow/pull/906)
* Bump zone.js from 0.14.10 to 0.15.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#907](https://github.com/Mastercard/flow/pull/907)
* Bump @types/node from 22.4.0 to 22.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#908](https://github.com/Mastercard/flow/pull/908)
* Bump tslib from 2.6.3 to 2.7.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#910](https://github.com/Mastercard/flow/pull/910)
* Bump @types/node from 22.5.0 to 22.5.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#912](https://github.com/Mastercard/flow/pull/912)
* Bump github/codeql-action from 3.26.5 to 3.26.6 by [@dependabot](https://github.com/dependabot) in [#913](https://github.com/Mastercard/flow/pull/913)
* Bump actions/upload-artifact from 4.3.6 to 4.4.0 by [@dependabot](https://github.com/dependabot) in [#914](https://github.com/Mastercard/flow/pull/914)
* Bump org.pitest:pitest-maven from 1.16.1 to 1.16.2 by [@dependabot](https://github.com/dependabot) in [#915](https://github.com/Mastercard/flow/pull/915)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.8.0 to 3.10.0 by [@dependabot](https://github.com/dependabot) in [#916](https://github.com/Mastercard/flow/pull/916)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.4.0 to 3.5.0 by [@dependabot](https://github.com/dependabot) in [#917](https://github.com/Mastercard/flow/pull/917)
* Bump jasmine-core from 5.2.0 to 5.3.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#919](https://github.com/Mastercard/flow/pull/919)
* Bump org.pitest:pitest-maven from 1.16.2 to 1.16.3 by [@dependabot](https://github.com/dependabot) in [#921](https://github.com/Mastercard/flow/pull/921)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.5 to 3.2.6 by [@dependabot](https://github.com/dependabot) in [#922](https://github.com/Mastercard/flow/pull/922)
* Bump github/codeql-action from 3.26.6 to 3.26.7 by [@dependabot](https://github.com/dependabot) in [#925](https://github.com/Mastercard/flow/pull/925)
* Bump actions/setup-java from 4.2.2 to 4.3.0 by [@dependabot](https://github.com/dependabot) in [#926](https://github.com/Mastercard/flow/pull/926)
* Bump @types/node from 22.5.2 to 22.5.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#923](https://github.com/Mastercard/flow/pull/923)
* Bump send and express in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#927](https://github.com/Mastercard/flow/pull/927)
* Bump body-parser from 1.20.2 to 1.20.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#931](https://github.com/Mastercard/flow/pull/931)
* Bump com.github.eirslett:frontend-maven-plugin from 1.15.0 to 1.15.1 by [@dependabot](https://github.com/dependabot) in [#937](https://github.com/Mastercard/flow/pull/937)
* Bump org.pitest:pitest-maven from 1.16.3 to 1.17.0 by [@dependabot](https://github.com/dependabot) in [#935](https://github.com/Mastercard/flow/pull/935)
* Bump babel-loader from 9.1.3 to 9.2.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#934](https://github.com/Mastercard/flow/pull/934)
* Bump github/codeql-action from 3.26.7 to 3.26.8 by [@dependabot](https://github.com/dependabot) in [#938](https://github.com/Mastercard/flow/pull/938)
* Bump actions/setup-node from 4.0.3 to 4.0.4 by [@dependabot](https://github.com/dependabot) in [#939](https://github.com/Mastercard/flow/pull/939)
* Bump actions/setup-java from 4.3.0 to 4.4.0 by [@dependabot](https://github.com/dependabot) in [#944](https://github.com/Mastercard/flow/pull/944)
* Bump actions/checkout from 4.1.7 to 4.2.0 by [@dependabot](https://github.com/dependabot) in [#945](https://github.com/Mastercard/flow/pull/945)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.6 to 3.2.7 by [@dependabot](https://github.com/dependabot) in [#947](https://github.com/Mastercard/flow/pull/947)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.17.2 to 2.18.0 by [@dependabot](https://github.com/dependabot) in [#948](https://github.com/Mastercard/flow/pull/948)
* Bump org.junit:junit-bom from 5.11.0 to 5.11.1 by [@dependabot](https://github.com/dependabot) in [#949](https://github.com/Mastercard/flow/pull/949)
* Bump @types/node from 22.5.5 to 22.7.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#950](https://github.com/Mastercard/flow/pull/950)
* Bump github/codeql-action from 3.26.8 to 3.26.9 by [@dependabot](https://github.com/dependabot) in [#946](https://github.com/Mastercard/flow/pull/946)

</details>

### Other Changes
* I've had to hunt this down one too many times by [@therealryan](https://github.com/therealryan) in [#849](https://github.com/Mastercard/flow/pull/849)
* Generated angular component usage diagram by [@therealryan](https://github.com/therealryan) in [#854](https://github.com/Mastercard/flow/pull/854)
* Using bowlby to simplify artifact service by [@therealryan](https://github.com/therealryan) in [#940](https://github.com/Mastercard/flow/pull/940)
* fixed links by [@therealryan](https://github.com/therealryan) in [#941](https://github.com/Mastercard/flow/pull/941)
* clarified contribution permission, fixed dead link by [@therealryan](https://github.com/therealryan) in [#942](https://github.com/Mastercard/flow/pull/942)

## New Contributors
* [@vchaitanya](https://github.com/vchaitanya) made their first contribution in [#943](https://github.com/Mastercard/flow/pull/943)

**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.5...v1.1.6

[Changes][v1.1.6]


<a id="v1.1.5"></a>
# [v1.1.5](https://github.com/Mastercard/flow/releases/tag/v1.1.5) - 2024-06-13

<!-- Release notes generated using configuration in .github/release.yml at v1.1.5 -->

## What's Changed
### Enhancements

* Improving dependency inheritance convenience by [@therealryan](https://github.com/therealryan) in [#835](https://github.com/Mastercard/flow/pull/835)
* Automated bom by [@therealryan](https://github.com/therealryan) in [#836](https://github.com/Mastercard/flow/pull/836)
* Added double-click support by [@therealryan](https://github.com/therealryan) in [#842](https://github.com/Mastercard/flow/pull/842)
* Basis correlation fix by [@therealryan](https://github.com/therealryan) in [#843](https://github.com/Mastercard/flow/pull/843)

### Dependencies

<details>
  <summary>Dependabot stuff</summary>

* Bump @types/node from 20.11.24 to 20.11.25 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#757](https://github.com/Mastercard/flow/pull/757)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.16.1 to 2.16.2 by [@dependabot](https://github.com/dependabot) in [#754](https://github.com/Mastercard/flow/pull/754)
* Bump mermaid from 10.8.0 to 10.9.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#756](https://github.com/Mastercard/flow/pull/756)
* Bump follow-redirects from 1.15.5 to 1.15.6 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#760](https://github.com/Mastercard/flow/pull/760)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.1.0 to 3.2.0 by [@dependabot](https://github.com/dependabot) in [#762](https://github.com/Mastercard/flow/pull/762)
* Bump @types/node from 20.11.25 to 20.11.28 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#764](https://github.com/Mastercard/flow/pull/764)
* Bump actions/setup-java from 4.1.0 to 4.2.1 by [@dependabot](https://github.com/dependabot) in [#765](https://github.com/Mastercard/flow/pull/765)
* Bump actions/checkout from 4.1.1 to 4.1.2 by [@dependabot](https://github.com/dependabot) in [#766](https://github.com/Mastercard/flow/pull/766)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.16.2 to 2.17.0 by [@dependabot](https://github.com/dependabot) in [#761](https://github.com/Mastercard/flow/pull/761)
* Bump @types/node from 20.11.28 to 20.11.30 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#769](https://github.com/Mastercard/flow/pull/769)
* Bump @babel/core from 7.24.0 to 7.24.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#770](https://github.com/Mastercard/flow/pull/770)
* Bump actions/cache from 4.0.1 to 4.0.2 by [@dependabot](https://github.com/dependabot) in [#768](https://github.com/Mastercard/flow/pull/768)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.0 to 3.2.1 by [@dependabot](https://github.com/dependabot) in [#767](https://github.com/Mastercard/flow/pull/767)
* Bump katex from 0.16.9 to 0.16.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#771](https://github.com/Mastercard/flow/pull/771)
* Bump express from 4.18.2 to 4.19.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#773](https://github.com/Mastercard/flow/pull/773)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.1 to 3.2.2 by [@dependabot](https://github.com/dependabot) in [#776](https://github.com/Mastercard/flow/pull/776)
* Bump @types/node from 20.11.30 to 20.12.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#778](https://github.com/Mastercard/flow/pull/778)
* Bump @types/node from 20.12.2 to 20.12.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#783](https://github.com/Mastercard/flow/pull/783)
* Bump org.jacoco:jacoco-maven-plugin from 0.8.11 to 0.8.12 by [@dependabot](https://github.com/dependabot) in [#782](https://github.com/Mastercard/flow/pull/782)
* Bump org.apache.maven.plugins:maven-source-plugin from 3.3.0 to 3.3.1 by [@dependabot](https://github.com/dependabot) in [#781](https://github.com/Mastercard/flow/pull/781)
* Bump io.github.bonigarcia:webdrivermanager from 5.7.0 to 5.8.0 by [@dependabot](https://github.com/dependabot) in [#780](https://github.com/Mastercard/flow/pull/780)
* Bump @babel/core from 7.24.3 to 7.24.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#779](https://github.com/Mastercard/flow/pull/779)
* Bump @types/node from 20.12.5 to 20.12.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#790](https://github.com/Mastercard/flow/pull/790)
* Bump stefanzweifel/git-auto-commit-action from 5.0.0 to 5.0.1 by [@dependabot](https://github.com/dependabot) in [#795](https://github.com/Mastercard/flow/pull/795)
* Bump org.slf4j:slf4j-simple from 2.0.12 to 2.0.13 by [@dependabot](https://github.com/dependabot) in [#794](https://github.com/Mastercard/flow/pull/794)
* Bump org.pitest:pitest-maven from 1.15.8 to 1.16.0 by [@dependabot](https://github.com/dependabot) in [#793](https://github.com/Mastercard/flow/pull/793)
* Bump com.github.vertical-blank:sql-formatter from 2.0.4 to 2.0.5 by [@dependabot](https://github.com/dependabot) in [#792](https://github.com/Mastercard/flow/pull/792)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.2 to 3.2.3 by [@dependabot](https://github.com/dependabot) in [#791](https://github.com/Mastercard/flow/pull/791)
* Bump org.apache.maven.plugins:maven-gpg-plugin from 3.2.3 to 3.2.4 by [@dependabot](https://github.com/dependabot) in [#796](https://github.com/Mastercard/flow/pull/796)
* Bump actions/upload-artifact from 4.3.1 to 4.3.2 by [@dependabot](https://github.com/dependabot) in [#797](https://github.com/Mastercard/flow/pull/797)
* Bump actions/checkout from 4.1.2 to 4.1.3 by [@dependabot](https://github.com/dependabot) in [#799](https://github.com/Mastercard/flow/pull/799)
* Bump actions/download-artifact from 4.1.4 to 4.1.5 by [@dependabot](https://github.com/dependabot) in [#798](https://github.com/Mastercard/flow/pull/798)
* Bump actions/upload-artifact from 4.3.2 to 4.3.3 by [@dependabot](https://github.com/dependabot) in [#800](https://github.com/Mastercard/flow/pull/800)
* Bump actions/download-artifact from 4.1.5 to 4.1.7 by [@dependabot](https://github.com/dependabot) in [#801](https://github.com/Mastercard/flow/pull/801)
* Bump actions/checkout from 4.1.3 to 4.1.4 by [@dependabot](https://github.com/dependabot) in [#802](https://github.com/Mastercard/flow/pull/802)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.5.2 to 3.5.3 by [@dependabot](https://github.com/dependabot) in [#804](https://github.com/Mastercard/flow/pull/804)
* Bump org.apache.maven.plugins:maven-deploy-plugin from 3.1.1 to 3.1.2 by [@dependabot](https://github.com/dependabot) in [#806](https://github.com/Mastercard/flow/pull/806)
* Bump com.fasterxml.jackson.core:jackson-databind from 2.17.0 to 2.17.1 by [@dependabot](https://github.com/dependabot) in [#807](https://github.com/Mastercard/flow/pull/807)
* Bump @babel/core from 7.24.4 to 7.24.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#808](https://github.com/Mastercard/flow/pull/808)
* Bump @types/node from 20.12.7 to 20.12.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#809](https://github.com/Mastercard/flow/pull/809)
* Bump zone.js from 0.14.4 to 0.14.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#810](https://github.com/Mastercard/flow/pull/810)
* Bump actions/checkout from 4.1.4 to 4.1.5 by [@dependabot](https://github.com/dependabot) in [#811](https://github.com/Mastercard/flow/pull/811)
* Bump ossf/scorecard-action from 2.3.1 to 2.3.3 by [@dependabot](https://github.com/dependabot) in [#812](https://github.com/Mastercard/flow/pull/812)
* Bump org.pitest:pitest-maven from 1.16.0 to 1.16.1 by [@dependabot](https://github.com/dependabot) in [#813](https://github.com/Mastercard/flow/pull/813)
* Bump info.picocli:picocli from 4.7.5 to 4.7.6 by [@dependabot](https://github.com/dependabot) in [#814](https://github.com/Mastercard/flow/pull/814)
* Bump @types/node from 20.12.8 to 20.12.11 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#815](https://github.com/Mastercard/flow/pull/815)
* Bump github/codeql-action from 2.13.4 to 3.25.5 by [@dependabot](https://github.com/dependabot) in [#817](https://github.com/Mastercard/flow/pull/817)
* Bump actions/checkout from 4.1.5 to 4.1.6 by [@dependabot](https://github.com/dependabot) in [#818](https://github.com/Mastercard/flow/pull/818)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.2.0 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#821](https://github.com/Mastercard/flow/pull/821)
* Bump github/codeql-action from 3.25.5 to 3.25.6 by [@dependabot](https://github.com/dependabot) in [#822](https://github.com/Mastercard/flow/pull/822)
* Bump zone.js from 0.14.5 to 0.14.6 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#824](https://github.com/Mastercard/flow/pull/824)
* Bump @types/node from 20.12.11 to 20.12.12 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#825](https://github.com/Mastercard/flow/pull/825)
* Bump @babel/core from 7.24.5 to 7.24.6 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#827](https://github.com/Mastercard/flow/pull/827)
* Bump mermaid from 10.9.0 to 10.9.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#826](https://github.com/Mastercard/flow/pull/826)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.5.3 to 3.6.0 by [@dependabot](https://github.com/dependabot) in [#829](https://github.com/Mastercard/flow/pull/829)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.6.3 to 3.7.0 by [@dependabot](https://github.com/dependabot) in [#830](https://github.com/Mastercard/flow/pull/830)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.4.1 to 3.5.0 by [@dependabot](https://github.com/dependabot) in [#831](https://github.com/Mastercard/flow/pull/831)
* Bump github/codeql-action from 3.25.6 to 3.25.7 by [@dependabot](https://github.com/dependabot) in [#832](https://github.com/Mastercard/flow/pull/832)
* Bump @types/node from 20.12.12 to 20.14.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#833](https://github.com/Mastercard/flow/pull/833)
* Bump github/codeql-action from 3.25.7 to 3.25.8 by [@dependabot](https://github.com/dependabot) in [#837](https://github.com/Mastercard/flow/pull/837)
* Bump @types/node from 20.14.0 to 20.14.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#838](https://github.com/Mastercard/flow/pull/838)
* Bump tslib from 2.6.2 to 2.6.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#839](https://github.com/Mastercard/flow/pull/839)
* Bump @babel/core from 7.24.6 to 7.24.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#841](https://github.com/Mastercard/flow/pull/841)
* Bump zone.js from 0.14.6 to 0.14.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#840](https://github.com/Mastercard/flow/pull/840)
* Bump braces from 3.0.2 to 3.0.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#844](https://github.com/Mastercard/flow/pull/844)

</details>


### Other Changes
* Removed sysout noise by [@therealryan](https://github.com/therealryan) in [#750](https://github.com/Mastercard/flow/pull/750)
* Restored mermaid links by [@therealryan](https://github.com/therealryan) in [#752](https://github.com/Mastercard/flow/pull/752)
* Linked to example in an obvious place by [@therealryan](https://github.com/therealryan) in [#758](https://github.com/Mastercard/flow/pull/758)
* Fixed misleading comments by [@therealryan](https://github.com/therealryan) in [#759](https://github.com/Mastercard/flow/pull/759)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.4...v1.1.5

[Changes][v1.1.5]


<a id="v1.1.4"></a>
# [v1.1.4](https://github.com/Mastercard/flow/releases/tag/v1.1.4) - 2024-03-07

<!-- Release notes generated using configuration in .github/release.yml at v1.1.4 -->

## What's Changed
### Enhancements
* Allowed affected row count to be modelled by [@therealryan](https://github.com/therealryan) in [#747](https://github.com/Mastercard/flow/pull/747)
### Dependencies

<details>
  <summary>Dependabot has been busy</summary>

* Bump @types/node from 20.10.6 to 20.10.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#681](https://github.com/Mastercard/flow/pull/681)
* Bump follow-redirects from 1.15.2 to 1.15.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#682](https://github.com/Mastercard/flow/pull/682)
* Bump actions/cache from 3.3.2 to 3.3.3 by [@dependabot](https://github.com/dependabot) in [#689](https://github.com/Mastercard/flow/pull/689)
* Bump actions/download-artifact from 4.1.0 to 4.1.1 by [@dependabot](https://github.com/dependabot) in [#691](https://github.com/Mastercard/flow/pull/691)
* Bump org.slf4j:slf4j-simple from 2.0.10 to 2.0.11 by [@dependabot](https://github.com/dependabot) in [#686](https://github.com/Mastercard/flow/pull/686)
* Bump org.apache.maven.plugins:maven-surefire-plugin from 3.2.3 to 3.2.5 by [@dependabot](https://github.com/dependabot) in [#684](https://github.com/Mastercard/flow/pull/684)
* Bump zone.js from 0.14.2 to 0.14.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#685](https://github.com/Mastercard/flow/pull/685)
* Bump actions/upload-artifact from 4.0.0 to 4.1.0 by [@dependabot](https://github.com/dependabot) in [#690](https://github.com/Mastercard/flow/pull/690)
* Bump @types/node from 20.10.7 to 20.11.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#693](https://github.com/Mastercard/flow/pull/693)
* Bump org.pitest:pitest-maven from 1.15.3 to 1.15.4 by [@dependabot](https://github.com/dependabot) in [#697](https://github.com/Mastercard/flow/pull/697)
* Bump actions/upload-artifact from 4.1.0 to 4.2.0 by [@dependabot](https://github.com/dependabot) in [#696](https://github.com/Mastercard/flow/pull/696)
* Bump actions/cache from 3.3.3 to 4.0.0 by [@dependabot](https://github.com/dependabot) in [#695](https://github.com/Mastercard/flow/pull/695)
* Bump @types/node from 20.11.1 to 20.11.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#700](https://github.com/Mastercard/flow/pull/700)
* Bump @babel/core from 7.23.7 to 7.23.9 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#705](https://github.com/Mastercard/flow/pull/705)
* Bump @types/node from 20.11.5 to 20.11.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#706](https://github.com/Mastercard/flow/pull/706)
* Bump actions/upload-artifact from 4.2.0 to 4.3.0 by [@dependabot](https://github.com/dependabot) in [#703](https://github.com/Mastercard/flow/pull/703)
* Bump org.pitest:pitest-maven from 1.15.4 to 1.15.6 by [@dependabot](https://github.com/dependabot) in [#711](https://github.com/Mastercard/flow/pull/711)
* Bump rhysd/changelog-from-release from 3.7.1 to 3.7.2 by [@dependabot](https://github.com/dependabot) in [#704](https://github.com/Mastercard/flow/pull/704)
* Bump org.junit:junit-bom from 5.10.1 to 5.10.2 by [@dependabot](https://github.com/dependabot) in [#713](https://github.com/Mastercard/flow/pull/713)
* Bump org.slf4j:slf4j-simple from 2.0.11 to 2.0.12 by [@dependabot](https://github.com/dependabot) in [#717](https://github.com/Mastercard/flow/pull/717)
* Bump org.pitest:pitest-maven from 1.15.6 to 1.15.7 by [@dependabot](https://github.com/dependabot) in [#718](https://github.com/Mastercard/flow/pull/718)
* Bump actions/setup-node from 4.0.1 to 4.0.2 by [@dependabot](https://github.com/dependabot) in [#719](https://github.com/Mastercard/flow/pull/719)
* Bump @types/node from 20.11.10 to 20.11.17 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#722](https://github.com/Mastercard/flow/pull/722)
* Bump actions/download-artifact from 4.1.1 to 4.1.2 by [@dependabot](https://github.com/dependabot) in [#721](https://github.com/Mastercard/flow/pull/721)
* Bump actions/upload-artifact from 4.3.0 to 4.3.1 by [@dependabot](https://github.com/dependabot) in [#720](https://github.com/Mastercard/flow/pull/720)
* Bump jasmine-core from 5.1.1 to 5.1.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#723](https://github.com/Mastercard/flow/pull/723)
* Bump org.pitest:pitest-maven from 1.15.7 to 1.15.8 by [@dependabot](https://github.com/dependabot) in [#726](https://github.com/Mastercard/flow/pull/726)
* Bump zone.js from 0.14.3 to 0.14.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#727](https://github.com/Mastercard/flow/pull/727)
* Bump @types/node from 20.11.17 to 20.11.19 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#728](https://github.com/Mastercard/flow/pull/728)
* Bump mermaid from 10.7.0 to 10.8.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#714](https://github.com/Mastercard/flow/pull/714)
* Bump ip from 2.0.0 to 2.0.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#729](https://github.com/Mastercard/flow/pull/729)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.5.1 to 3.5.2 by [@dependabot](https://github.com/dependabot) in [#732](https://github.com/Mastercard/flow/pull/732)
* Bump org.codehaus.mojo:exec-maven-plugin from 3.1.1 to 3.2.0 by [@dependabot](https://github.com/dependabot) in [#734](https://github.com/Mastercard/flow/pull/734)
* Bump karma from 6.4.2 to 6.4.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#737](https://github.com/Mastercard/flow/pull/737)
* Bump @types/node from 20.11.19 to 20.11.20 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#735](https://github.com/Mastercard/flow/pull/735)
* Bump actions/setup-java from 4.0.0 to 4.1.0 by [@dependabot](https://github.com/dependabot) in [#739](https://github.com/Mastercard/flow/pull/739)
* Bump @babel/core from 7.23.9 to 7.24.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#743](https://github.com/Mastercard/flow/pull/743)
* Bump @types/node from 20.11.20 to 20.11.24 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#745](https://github.com/Mastercard/flow/pull/745)
* Bump actions/download-artifact from 4.1.2 to 4.1.4 by [@dependabot](https://github.com/dependabot) in [#740](https://github.com/Mastercard/flow/pull/740)
* Bump actions/cache from 4.0.0 to 4.0.1 by [@dependabot](https://github.com/dependabot) in [#741](https://github.com/Mastercard/flow/pull/741)

</details>

### Other Changes
* sonar now requires 17+ by [@therealryan](https://github.com/therealryan) in [#692](https://github.com/Mastercard/flow/pull/692)
* Moving to npm rather than yarn by [@therealryan](https://github.com/therealryan) in [#694](https://github.com/Mastercard/flow/pull/694)
* Removing action runner hardening by [@therealryan](https://github.com/therealryan) in [#712](https://github.com/Mastercard/flow/pull/712)
* Removed mermaid links - github no longer renders them by [@therealryan](https://github.com/therealryan) in [#738](https://github.com/Mastercard/flow/pull/738)
* Squashed some low-hanging mutants by [@therealryan](https://github.com/therealryan) in [#748](https://github.com/Mastercard/flow/pull/748)
* corrected release node version to match the rest of the workflows by [@therealryan](https://github.com/therealryan) in [#749](https://github.com/Mastercard/flow/pull/749)
* Local node install is more ephemeral by [@therealryan](https://github.com/therealryan) in [#751](https://github.com/Mastercard/flow/pull/751)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.2...v1.1.4

[Changes][v1.1.4]


<a id="v1.1.2"></a>
# [v1.1.2](https://github.com/Mastercard/flow/releases/tag/v1.1.2) - 2024-01-05

<!-- Release notes generated using configuration in .github/release.yml at v1.1.2 -->

## What's Changed
### Other Changes
* Release build fix by [@therealryan](https://github.com/therealryan) in [#679](https://github.com/Mastercard/flow/pull/679)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v1.1.1...v1.1.2

[Changes][v1.1.2]


<a id="v1.0.0"></a>
# [v1.0.0](https://github.com/Mastercard/flow/releases/tag/v1.0.0) - 2023-10-10

<!-- Release notes generated using configuration in .github/release.yml at v1.0.0 -->

## What's Changed
### Enhancements
* Added query convenience methods by [@therealryan](https://github.com/therealryan) in [#463](https://github.com/Mastercard/flow/pull/463)
* No point in the tab bar if there's only one tab with content by [@therealryan](https://github.com/therealryan) in [#464](https://github.com/Mastercard/flow/pull/464)
* SUT highlight by [@therealryan](https://github.com/therealryan) in [#545](https://github.com/Mastercard/flow/pull/545)
* Validation check for lazy model tagging by [@therealryan](https://github.com/therealryan) in [#546](https://github.com/Mastercard/flow/pull/546)
* Report naming api by [@therealryan](https://github.com/therealryan) in [#559](https://github.com/Mastercard/flow/pull/559)
### Dependencies
<details>
<summary>Dependabot has been busy</summary>

* Bump @adobe/css-tools from 4.0.1 to 4.3.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#523](https://github.com/Mastercard/flow/pull/523)
* Bump @babel/core from 7.22.10 to 7.22.11 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#514](https://github.com/Mastercard/flow/pull/514)
* Bump @babel/core from 7.22.11 to 7.22.17 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#537](https://github.com/Mastercard/flow/pull/537)
* Bump @babel/core from 7.22.17 to 7.22.20 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#544](https://github.com/Mastercard/flow/pull/544)
* Bump @babel/core from 7.22.20 to 7.23.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#564](https://github.com/Mastercard/flow/pull/564)
* Bump @babel/core from 7.22.8 to 7.22.9 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#465](https://github.com/Mastercard/flow/pull/465)
* Bump @babel/core from 7.22.9 to 7.22.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#502](https://github.com/Mastercard/flow/pull/502)
* Bump @types/d3 from 7.4.0 to 7.4.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#549](https://github.com/Mastercard/flow/pull/549)
* Bump @types/dompurify from 3.0.2 to 3.0.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#551](https://github.com/Mastercard/flow/pull/551)
* Bump @types/jasmine from 4.3.5 to 4.3.6 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#542](https://github.com/Mastercard/flow/pull/542)
* Bump @types/jasmine from 4.3.6 to 5.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#575](https://github.com/Mastercard/flow/pull/575)
* Bump @types/node from 20.4.1 to 20.4.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#466](https://github.com/Mastercard/flow/pull/466)
* Bump @types/node from 20.4.2 to 20.4.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#473](https://github.com/Mastercard/flow/pull/473)
* Bump @types/node from 20.4.4 to 20.4.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#491](https://github.com/Mastercard/flow/pull/491)
* Bump @types/node from 20.4.5 to 20.4.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#497](https://github.com/Mastercard/flow/pull/497)
* Bump @types/node from 20.4.8 to 20.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#504](https://github.com/Mastercard/flow/pull/504)
* Bump @types/node from 20.5.0 to 20.5.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#511](https://github.com/Mastercard/flow/pull/511)
* Bump @types/node from 20.5.1 to 20.5.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#522](https://github.com/Mastercard/flow/pull/522)
* Bump @types/node from 20.5.7 to 20.5.9 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#525](https://github.com/Mastercard/flow/pull/525)
* Bump @types/node from 20.5.9 to 20.6.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#536](https://github.com/Mastercard/flow/pull/536)
* Bump @types/node from 20.6.0 to 20.6.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#540](https://github.com/Mastercard/flow/pull/540)
* Bump @types/node from 20.6.2 to 20.6.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#550](https://github.com/Mastercard/flow/pull/550)
* Bump @types/node from 20.6.5 to 20.8.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#563](https://github.com/Mastercard/flow/pull/563)
* Bump @types/node from 20.8.0 to 20.8.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#576](https://github.com/Mastercard/flow/pull/576)
* Bump actions/cache from 3.3.1 to 3.3.2 by [@dependabot](https://github.com/dependabot) in [#532](https://github.com/Mastercard/flow/pull/532)
* Bump actions/checkout from 3.5.3 to 3.6.0 by [@dependabot](https://github.com/dependabot) in [#517](https://github.com/Mastercard/flow/pull/517)
* Bump actions/checkout from 3.6.0 to 4.0.0 by [@dependabot](https://github.com/dependabot) in [#533](https://github.com/Mastercard/flow/pull/533)
* Bump actions/checkout from 4.0.0 to 4.1.0 by [@dependabot](https://github.com/dependabot) in [#556](https://github.com/Mastercard/flow/pull/556)
* Bump actions/setup-java from 3.11.0 to 3.12.0 by [@dependabot](https://github.com/dependabot) in [#492](https://github.com/Mastercard/flow/pull/492)
* Bump actions/setup-java from 3.12.0 to 3.13.0 by [@dependabot](https://github.com/dependabot) in [#557](https://github.com/Mastercard/flow/pull/557)
* Bump actions/setup-node from 3.7.0 to 3.8.1 by [@dependabot](https://github.com/dependabot) in [#509](https://github.com/Mastercard/flow/pull/509)
* Bump actions/upload-artifact from 3.1.2 to 3.1.3 by [@dependabot](https://github.com/dependabot) in [#531](https://github.com/Mastercard/flow/pull/531)
* Bump com.github.eirslett:frontend-maven-plugin from 1.13.4 to 1.14.0 by [@dependabot](https://github.com/dependabot) in [#539](https://github.com/Mastercard/flow/pull/539)
* Bump com.h2database:h2 from 2.2.220 to 2.2.222 by [@dependabot](https://github.com/dependabot) in [#529](https://github.com/Mastercard/flow/pull/529)
* Bump com.h2database:h2 from 2.2.222 to 2.2.224 by [@dependabot](https://github.com/dependabot) in [#554](https://github.com/Mastercard/flow/pull/554)
* Bump info.picocli:picocli from 4.7.4 to 4.7.5 by [@dependabot](https://github.com/dependabot) in [#518](https://github.com/Mastercard/flow/pull/518)
* Bump io.github.bonigarcia:webdrivermanager from 5.3.3 to 5.5.2 by [@dependabot](https://github.com/dependabot) in [#521](https://github.com/Mastercard/flow/pull/521)
* Bump io.github.bonigarcia:webdrivermanager from 5.5.2 to 5.5.3 by [@dependabot](https://github.com/dependabot) in [#528](https://github.com/Mastercard/flow/pull/528)
* Bump jasmine-core from 5.0.1 to 5.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#474](https://github.com/Mastercard/flow/pull/474)
* Bump jasmine-core from 5.1.0 to 5.1.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#513](https://github.com/Mastercard/flow/pull/513)
* Bump mermaid from 10.2.4 to 10.3.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#487](https://github.com/Mastercard/flow/pull/487)
* Bump mermaid from 10.3.0 to 10.3.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#503](https://github.com/Mastercard/flow/pull/503)
* Bump mermaid from 10.3.1 to 10.4.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#516](https://github.com/Mastercard/flow/pull/516)
* Bump mermaid from 10.4.0 to 10.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#572](https://github.com/Mastercard/flow/pull/572)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.3.0 to 3.4.0 by [@dependabot](https://github.com/dependabot) in [#519](https://github.com/Mastercard/flow/pull/519)
* Bump org.apache.maven.plugins:maven-enforcer-plugin from 3.4.0 to 3.4.1 by [@dependabot](https://github.com/dependabot) in [#535](https://github.com/Mastercard/flow/pull/535)
* Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.5.0 to 3.6.0 by [@dependabot](https://github.com/dependabot) in [#538](https://github.com/Mastercard/flow/pull/538)
* Bump org.apache.maven.plugins:maven-shade-plugin from 3.5.0 to 3.5.1 by [@dependabot](https://github.com/dependabot) in [#552](https://github.com/Mastercard/flow/pull/552)
* Bump org.pitest:pitest-maven from 1.14.2 to 1.14.3 by [@dependabot](https://github.com/dependabot) in [#501](https://github.com/Mastercard/flow/pull/501)
* Bump org.pitest:pitest-maven from 1.14.3 to 1.14.4 by [@dependabot](https://github.com/dependabot) in [#508](https://github.com/Mastercard/flow/pull/508)
* Bump org.pitest:pitest-maven from 1.14.4 to 1.15.0 by [@dependabot](https://github.com/dependabot) in [#553](https://github.com/Mastercard/flow/pull/553)
* Bump org.seleniumhq.selenium:selenium-java from 4.10.0 to 4.11.0 by [@dependabot](https://github.com/dependabot) in [#498](https://github.com/Mastercard/flow/pull/498)
* Bump org.seleniumhq.selenium:selenium-java from 4.11.0 to 4.12.0 by [@dependabot](https://github.com/dependabot) in [#527](https://github.com/Mastercard/flow/pull/527)
* Bump org.seleniumhq.selenium:selenium-java from 4.12.0 to 4.12.1 by [@dependabot](https://github.com/dependabot) in [#534](https://github.com/Mastercard/flow/pull/534)
* Bump org.seleniumhq.selenium:selenium-java from 4.12.1 to 4.13.0 by [@dependabot](https://github.com/dependabot) in [#561](https://github.com/Mastercard/flow/pull/561)
* Bump org.slf4j:slf4j-simple from 2.0.7 to 2.0.9 by [@dependabot](https://github.com/dependabot) in [#530](https://github.com/Mastercard/flow/pull/530)
* Bump ossf/scorecard-action from 2.2.0 to 2.3.0 by [@dependabot](https://github.com/dependabot) in [#571](https://github.com/Mastercard/flow/pull/571)
* Bump stefanzweifel/git-auto-commit-action from 4.16.0 to 5.0.0 by [@dependabot](https://github.com/dependabot) in [#570](https://github.com/Mastercard/flow/pull/570)
* Bump step-security/harden-runner from 2.4.1 to 2.5.0 by [@dependabot](https://github.com/dependabot) in [#493](https://github.com/Mastercard/flow/pull/493)
* Bump step-security/harden-runner from 2.5.0 to 2.5.1 by [@dependabot](https://github.com/dependabot) in [#500](https://github.com/Mastercard/flow/pull/500)
* Bump step-security/harden-runner from 2.5.1 to 2.6.0 by [@dependabot](https://github.com/dependabot) in [#569](https://github.com/Mastercard/flow/pull/569)
* Bump tslib from 2.6.0 to 2.6.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#488](https://github.com/Mastercard/flow/pull/488)
* Bump tslib from 2.6.1 to 2.6.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#510](https://github.com/Mastercard/flow/pull/510)

</details>

### Other Changes
* Using junit bom by [@therealryan](https://github.com/therealryan) in [#475](https://github.com/Mastercard/flow/pull/475)
* LoC is not interesting enough to merit a badge by [@therealryan](https://github.com/therealryan) in [#486](https://github.com/Mastercard/flow/pull/486)
* BoM has made this workaround extraneous by [@therealryan](https://github.com/therealryan) in [#547](https://github.com/Mastercard/flow/pull/547)
* Improved linux behaviours by [@therealryan](https://github.com/therealryan) in [#548](https://github.com/Mastercard/flow/pull/548)
* Corrected system definition by [@therealryan](https://github.com/therealryan) in [#560](https://github.com/Mastercard/flow/pull/560)
* Diff demo by [@therealryan](https://github.com/therealryan) in [#568](https://github.com/Mastercard/flow/pull/568)
* Perhaps it's time to stop swithering? by [@therealryan](https://github.com/therealryan) in [#577](https://github.com/Mastercard/flow/pull/577)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.16...v1.0.0

[Changes][v1.0.0]


<a id="v0.0.16"></a>
# [v0.0.16](https://github.com/Mastercard/flow/releases/tag/v0.0.16) - 2023-07-13

<!-- Release notes generated using configuration in .github/release.yml at v0.0.16 -->

## What's Changed
### Enhancements
* System diagram by [@therealryan](https://github.com/therealryan) in [#443](https://github.com/Mastercard/flow/pull/443)
* Testing for system diagrams by [@therealryan](https://github.com/therealryan) in [#453](https://github.com/Mastercard/flow/pull/453)
* Improved diagram performance by [@therealryan](https://github.com/therealryan) in [#456](https://github.com/Mastercard/flow/pull/456)
* Diagram controls by [@therealryan](https://github.com/therealryan) in [#459](https://github.com/Mastercard/flow/pull/459)
* bom by [@therealryan](https://github.com/therealryan) in [#460](https://github.com/Mastercard/flow/pull/460)
### Dependencies
* Bump tslib from 2.5.3 to 2.6.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#436](https://github.com/Mastercard/flow/pull/436)
* Bump @types/node from 20.3.1 to 20.3.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#438](https://github.com/Mastercard/flow/pull/438)
* Bump frontend-maven-plugin from 1.13.3 to 1.13.4 by [@dependabot](https://github.com/dependabot) in [#440](https://github.com/Mastercard/flow/pull/440)
* Bump @types/jasmine from 4.3.4 to 4.3.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#439](https://github.com/Mastercard/flow/pull/439)
* Bump h2 from 2.1.214 to 2.2.220 in /example by [@dependabot](https://github.com/dependabot) in [#442](https://github.com/Mastercard/flow/pull/442)
* Bump actions/setup-node from 3.6.0 to 3.7.0 by [@dependabot](https://github.com/dependabot) in [#447](https://github.com/Mastercard/flow/pull/447)
* Bump @babel/core from 7.22.5 to 7.22.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#450](https://github.com/Mastercard/flow/pull/450)
* Bump @types/node from 20.3.3 to 20.4.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#448](https://github.com/Mastercard/flow/pull/448)
* Bump semver from 5.7.1 to 5.7.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#458](https://github.com/Mastercard/flow/pull/458)
### Other Changes
* Hopefully improves sonar coverage by [@therealryan](https://github.com/therealryan) in [#454](https://github.com/Mastercard/flow/pull/454)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.15...v0.0.16

[Changes][v0.0.16]


<a id="v0.0.15"></a>
# [v0.0.15](https://github.com/Mastercard/flow/releases/tag/v0.0.15) - 2023-06-28

<!-- Release notes generated using configuration in .github/release.yml at v0.0.15 -->

## What's Changed
### Enhancements
* Avoided semantic diffs, fixed summary/change link [@therealryan](https://github.com/therealryan) in [#435](https://github.com/Mastercard/flow/pull/435)
### Dependencies
* Bump maven-shade-plugin from 3.4.1 to 3.5.0 by [@dependabot](https://github.com/dependabot) in [#421](https://github.com/Mastercard/flow/pull/421)
* Bump @types/node from 20.3.0 to 20.3.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#425](https://github.com/Mastercard/flow/pull/425)
* Bump pitest-maven from 1.14.1 to 1.14.2 by [@dependabot](https://github.com/dependabot) in [#429](https://github.com/Mastercard/flow/pull/429)
* Bump ossf/scorecard-action from 2.1.3 to 2.2.0 by [@dependabot](https://github.com/dependabot) in [#431](https://github.com/Mastercard/flow/pull/431)
* Bump step-security/harden-runner from 2.4.0 to 2.4.1 by [@dependabot](https://github.com/dependabot) in [#432](https://github.com/Mastercard/flow/pull/432)
* Bump @types/jasmine from 4.3.2 to 4.3.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#434](https://github.com/Mastercard/flow/pull/434)
* Bump karma-coverage from 2.2.0 to 2.2.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#427](https://github.com/Mastercard/flow/pull/427)
* Bump jasmine-core from 4.6.0 to 5.0.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#423](https://github.com/Mastercard/flow/pull/423)
* Bump frontend-maven-plugin from 1.12.1 to 1.13.3 by [@dependabot](https://github.com/dependabot) in [#430](https://github.com/Mastercard/flow/pull/430)
### Other Changes
* Added changelog automation by [@therealryan](https://github.com/therealryan) in [#420](https://github.com/Mastercard/flow/pull/420)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.14...v0.0.15

[Changes][v0.0.15]


<a id="v0.0.14"></a>
# [v0.0.14](https://github.com/Mastercard/flow/releases/tag/v0.0.14) - 2023-06-14

<!-- Release notes generated using configuration in .github/release.yml at v0.0.14 -->

## What's Changed
### Enhancements
* Adding option to batch validation checks by [@therealryan](https://github.com/therealryan) in [#374](https://github.com/Mastercard/flow/pull/374)
* Added coverage metric in report by [@therealryan](https://github.com/therealryan) in [#391](https://github.com/Mastercard/flow/pull/391)
* Replacing diff component by [@therealryan](https://github.com/therealryan) in [#406](https://github.com/Mastercard/flow/pull/406)
* Embedded icons by [@therealryan](https://github.com/therealryan) in [#418](https://github.com/Mastercard/flow/pull/418)
### Dependencies
* Bump maven-enforcer-plugin from 3.2.1 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#329](https://github.com/Mastercard/flow/pull/329)
* Bump jacoco-maven-plugin from 0.8.8 to 0.8.9 by [@dependabot](https://github.com/dependabot) in [#330](https://github.com/Mastercard/flow/pull/330)
* Bump step-security/harden-runner from 2.2.1 to 2.3.0 by [@dependabot](https://github.com/dependabot) in [#333](https://github.com/Mastercard/flow/pull/333)
* Bump github/codeql-action from 2.2.9 to 2.2.11 by [@dependabot](https://github.com/dependabot) in [#334](https://github.com/Mastercard/flow/pull/334)
* Bump picocli from 4.7.1 to 4.7.2 by [@dependabot](https://github.com/dependabot) in [#331](https://github.com/Mastercard/flow/pull/331)
* Bump pitest-maven from 1.11.7 to 1.12.0 by [@dependabot](https://github.com/dependabot) in [#332](https://github.com/Mastercard/flow/pull/332)
* Bump actions/checkout from 3.5.0 to 3.5.2 by [@dependabot](https://github.com/dependabot) in [#339](https://github.com/Mastercard/flow/pull/339)
* Bump github/codeql-action from 2.2.11 to 2.2.12 by [@dependabot](https://github.com/dependabot) in [#340](https://github.com/Mastercard/flow/pull/340)
* Bump picocli from 4.7.2 to 4.7.3 by [@dependabot](https://github.com/dependabot) in [#346](https://github.com/Mastercard/flow/pull/346)
* Bump selenium-java from 4.8.3 to 4.9.0 by [@dependabot](https://github.com/dependabot) in [#347](https://github.com/Mastercard/flow/pull/347)
* Bump github/codeql-action from 2.2.12 to 2.3.0 by [@dependabot](https://github.com/dependabot) in [#352](https://github.com/Mastercard/flow/pull/352)
* Bump karma from 6.4.1 to 6.4.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#353](https://github.com/Mastercard/flow/pull/353)
* Bump @types/node from 18.15.11 to 18.16.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#350](https://github.com/Mastercard/flow/pull/350)
* Bump karma-chrome-launcher from 3.1.1 to 3.2.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#355](https://github.com/Mastercard/flow/pull/355)
* Bump jackson-databind from 2.14.2 to 2.15.0 by [@dependabot](https://github.com/dependabot) in [#348](https://github.com/Mastercard/flow/pull/348)
* Bump pitest-maven from 1.12.0 to 1.13.0 by [@dependabot](https://github.com/dependabot) in [#345](https://github.com/Mastercard/flow/pull/345)
* Bump step-security/harden-runner from 2.3.0 to 2.3.1 by [@dependabot](https://github.com/dependabot) in [#351](https://github.com/Mastercard/flow/pull/351)
* Bump jacoco-maven-plugin from 0.8.9 to 0.8.10 by [@dependabot](https://github.com/dependabot) in [#356](https://github.com/Mastercard/flow/pull/356)
* Bump junit-jupiter from 5.9.2 to 5.9.3 by [@dependabot](https://github.com/dependabot) in [#357](https://github.com/Mastercard/flow/pull/357)
* Bump @babel/core from 7.21.4 to 7.21.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#361](https://github.com/Mastercard/flow/pull/361)
* Bump @types/node from 18.16.0 to 18.16.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#362](https://github.com/Mastercard/flow/pull/362)
* Bump junit-platform-launcher from 1.9.2 to 1.9.3 by [@dependabot](https://github.com/dependabot) in [#358](https://github.com/Mastercard/flow/pull/358)
* Bump github/codeql-action from 2.3.0 to 2.3.2 by [@dependabot](https://github.com/dependabot) in [#359](https://github.com/Mastercard/flow/pull/359)
* Bump rxjs from 7.8.0 to 7.8.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#360](https://github.com/Mastercard/flow/pull/360)
* Bump pitest-maven from 1.13.0 to 1.13.1 by [@dependabot](https://github.com/dependabot) in [#367](https://github.com/Mastercard/flow/pull/367)
* Bump @types/node from 18.16.3 to 20.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#368](https://github.com/Mastercard/flow/pull/368)
* Bump github/codeql-action from 2.3.2 to 2.3.3 by [@dependabot](https://github.com/dependabot) in [#369](https://github.com/Mastercard/flow/pull/369)
* Bump @babel/core from 7.21.5 to 7.21.8 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#372](https://github.com/Mastercard/flow/pull/372)
* Bump step-security/harden-runner from 2.3.1 to 2.4.0 by [@dependabot](https://github.com/dependabot) in [#370](https://github.com/Mastercard/flow/pull/370)
* Bump maven-surefire-plugin from 3.0.0 to 3.1.0 by [@dependabot](https://github.com/dependabot) in [#365](https://github.com/Mastercard/flow/pull/365)
* Bump maven-gpg-plugin from 3.0.1 to 3.1.0 by [@dependabot](https://github.com/dependabot) in [#366](https://github.com/Mastercard/flow/pull/366)
* Bump @types/node from 20.1.0 to 20.1.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#379](https://github.com/Mastercard/flow/pull/379)
* Bump selenium-java from 4.9.0 to 4.9.1 by [@dependabot](https://github.com/dependabot) in [#375](https://github.com/Mastercard/flow/pull/375)
* Bump webdrivermanager from 5.3.2 to 5.3.3 by [@dependabot](https://github.com/dependabot) in [#376](https://github.com/Mastercard/flow/pull/376)
* Bump maven-source-plugin from 3.2.1 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#384](https://github.com/Mastercard/flow/pull/384)
* Bump @types/node from 20.1.4 to 20.2.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#385](https://github.com/Mastercard/flow/pull/385)
* Bump tslib from 2.5.0 to 2.5.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#386](https://github.com/Mastercard/flow/pull/386)
* Bump jackson-databind from 2.15.0 to 2.15.1 by [@dependabot](https://github.com/dependabot) in [#382](https://github.com/Mastercard/flow/pull/382)
* Bump pitest-maven from 1.13.1 to 1.14.0 by [@dependabot](https://github.com/dependabot) in [#383](https://github.com/Mastercard/flow/pull/383)
* Bump socket.io-parser from 4.2.1 to 4.2.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#389](https://github.com/Mastercard/flow/pull/389)
* Bump sql-formatter from 2.0.3 to 2.0.4 by [@dependabot](https://github.com/dependabot) in [#392](https://github.com/Mastercard/flow/pull/392)
* Bump pitest-maven from 1.14.0 to 1.14.1 by [@dependabot](https://github.com/dependabot) in [#393](https://github.com/Mastercard/flow/pull/393)
* Bump @types/jasmine from 4.3.1 to 4.3.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#394](https://github.com/Mastercard/flow/pull/394)
* Bump @babel/core from 7.21.8 to 7.22.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#395](https://github.com/Mastercard/flow/pull/395)
* Bump github/codeql-action from 2.3.3 to 2.3.5 by [@dependabot](https://github.com/dependabot) in [#398](https://github.com/Mastercard/flow/pull/398)
* Bump @types/node from 20.2.3 to 20.2.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#397](https://github.com/Mastercard/flow/pull/397)
* Bump jackson-databind from 2.15.1 to 2.15.2 by [@dependabot](https://github.com/dependabot) in [#400](https://github.com/Mastercard/flow/pull/400)
* Bump maven-release-plugin from 3.0.0 to 3.0.1 by [@dependabot](https://github.com/dependabot) in [#401](https://github.com/Mastercard/flow/pull/401)
* Bump picocli from 4.7.3 to 4.7.4 by [@dependabot](https://github.com/dependabot) in [#402](https://github.com/Mastercard/flow/pull/402)
* Bump github/codeql-action from 2.3.5 to 2.3.6 by [@dependabot](https://github.com/dependabot) in [#404](https://github.com/Mastercard/flow/pull/404)
* Bump tslib from 2.5.2 to 2.5.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#405](https://github.com/Mastercard/flow/pull/405)
* Bump maven-surefire-plugin from 3.1.0 to 3.1.2 by [@dependabot](https://github.com/dependabot) in [#410](https://github.com/Mastercard/flow/pull/410)
* Bump github/codeql-action from 2.3.6 to 2.13.4 by [@dependabot](https://github.com/dependabot) in [#413](https://github.com/Mastercard/flow/pull/413)
* Bump actions/checkout from 3.5.2 to 3.5.3 by [@dependabot](https://github.com/dependabot) in [#414](https://github.com/Mastercard/flow/pull/414)
* Bump karma-jasmine-html-reporter from 2.0.0 to 2.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#417](https://github.com/Mastercard/flow/pull/417)
* Bump @babel/core from 7.22.1 to 7.22.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#412](https://github.com/Mastercard/flow/pull/412)
* Bump selenium-java from 4.9.1 to 4.10.0 by [@dependabot](https://github.com/dependabot) in [#411](https://github.com/Mastercard/flow/pull/411)
* Bump @types/node from 20.2.5 to 20.3.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#416](https://github.com/Mastercard/flow/pull/416)
### Other Changes
* Mermaid details by [@therealryan](https://github.com/therealryan) in [#337](https://github.com/Mastercard/flow/pull/337)
* corrected typo by [@therealryan](https://github.com/therealryan) in [#364](https://github.com/Mastercard/flow/pull/364)
* Material upgrade by [@therealryan](https://github.com/therealryan) in [#380](https://github.com/Mastercard/flow/pull/380)
* Fixed mutant by [@therealryan](https://github.com/therealryan) in [#388](https://github.com/Mastercard/flow/pull/388)
* Fixed test dependencies by [@therealryan](https://github.com/therealryan) in [#399](https://github.com/Mastercard/flow/pull/399)
* Enabling angular unit tests by [@therealryan](https://github.com/therealryan) in [#407](https://github.com/Mastercard/flow/pull/407)
* Fixed links by [@therealryan](https://github.com/therealryan) in [#409](https://github.com/Mastercard/flow/pull/409)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.13...v0.0.14

[Changes][v0.0.14]


<a id="v0.0.13"></a>
# [v0.0.13](https://github.com/Mastercard/flow/releases/tag/v0.0.13) - 2023-06-14

<!-- Release notes generated using configuration in .github/release.yml at v0.0.13 -->

## What's Changed
### Enhancements
* Extended SQL message field type support by [@therealryan](https://github.com/therealryan) in [#292](https://github.com/Mastercard/flow/pull/292)
* Updated the UI less often when loading models for diffing by [@therealryan](https://github.com/therealryan) in [#321](https://github.com/Mastercard/flow/pull/321)
### Dependencies
* Bump jline.version from 3.22.0 to 3.23.0 by [@dependabot](https://github.com/dependabot) in [#283](https://github.com/Mastercard/flow/pull/283)
* Bump really-executable-jar-maven-plugin from 2.0.0 to 2.1.1 by [@dependabot](https://github.com/dependabot) in [#285](https://github.com/Mastercard/flow/pull/285)
* Bump @types/node from 18.14.6 to 18.15.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#286](https://github.com/Mastercard/flow/pull/286)
* Bump github/codeql-action from 2.2.5 to 2.2.6 by [@dependabot](https://github.com/dependabot) in [#289](https://github.com/Mastercard/flow/pull/289)
* Bump step-security/harden-runner from 2.2.0 to 2.2.1 by [@dependabot](https://github.com/dependabot) in [#290](https://github.com/Mastercard/flow/pull/290)
* Bump actions/cache from 3.2.6 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#291](https://github.com/Mastercard/flow/pull/291)
* Bump pitest-maven from 1.11.4 to 1.11.5 by [@dependabot](https://github.com/dependabot) in [#295](https://github.com/Mastercard/flow/pull/295)
* Bump slf4j-simple from 2.0.6 to 2.0.7 by [@dependabot](https://github.com/dependabot) in [#296](https://github.com/Mastercard/flow/pull/296)
* Bump maven-surefire-plugin from 3.0.0-M9 to 3.0.0 by [@dependabot](https://github.com/dependabot) in [#297](https://github.com/Mastercard/flow/pull/297)
* Bump github/codeql-action from 2.2.6 to 2.2.7 by [@dependabot](https://github.com/dependabot) in [#302](https://github.com/Mastercard/flow/pull/302)
* Bump actions/cache from 3.3.0 to 3.3.1 by [@dependabot](https://github.com/dependabot) in [#303](https://github.com/Mastercard/flow/pull/303)
* Bump actions/checkout from 3.3.0 to 3.4.0 by [@dependabot](https://github.com/dependabot) in [#305](https://github.com/Mastercard/flow/pull/305)
* Bump @types/node from 18.15.0 to 18.15.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#301](https://github.com/Mastercard/flow/pull/301)
* Bump @babel/core from 7.21.0 to 7.21.3 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#299](https://github.com/Mastercard/flow/pull/299)
* Bump jasmine-core from 4.5.0 to 4.6.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#300](https://github.com/Mastercard/flow/pull/300)
* Bump maven-resources-plugin from 3.3.0 to 3.3.1 by [@dependabot](https://github.com/dependabot) in [#309](https://github.com/Mastercard/flow/pull/309)
* Bump maven-deploy-plugin from 3.1.0 to 3.1.1 by [@dependabot](https://github.com/dependabot) in [#310](https://github.com/Mastercard/flow/pull/310)
* Bump selenium-java from 4.8.1 to 4.8.3 by [@dependabot](https://github.com/dependabot) in [#312](https://github.com/Mastercard/flow/pull/312)
* Bump maven-release-plugin from 3.0.0-M7 to 3.0.0 by [@dependabot](https://github.com/dependabot) in [#313](https://github.com/Mastercard/flow/pull/313)
* Bump actions/checkout from 3.4.0 to 3.5.0 by [@dependabot](https://github.com/dependabot) in [#315](https://github.com/Mastercard/flow/pull/315)
* Bump @types/node from 18.15.3 to 18.15.10 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#316](https://github.com/Mastercard/flow/pull/316)
* Bump pitest-maven from 1.11.5 to 1.11.7 by [@dependabot](https://github.com/dependabot) in [#311](https://github.com/Mastercard/flow/pull/311)
* Bump github/codeql-action from 2.2.7 to 2.2.8 by [@dependabot](https://github.com/dependabot) in [#314](https://github.com/Mastercard/flow/pull/314)
* Bump @babel/core from 7.21.3 to 7.21.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#322](https://github.com/Mastercard/flow/pull/322)
* Bump @types/node from 18.15.10 to 18.15.11 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#323](https://github.com/Mastercard/flow/pull/323)
* Bump github/codeql-action from 2.2.8 to 2.2.9 by [@dependabot](https://github.com/dependabot) in [#324](https://github.com/Mastercard/flow/pull/324)
* Bump ossf/scorecard-action from 2.1.2 to 2.1.3 by [@dependabot](https://github.com/dependabot) in [#325](https://github.com/Mastercard/flow/pull/325)
* Bump actions/setup-java from 3.10.0 to 3.11.0 by [@dependabot](https://github.com/dependabot) in [#326](https://github.com/Mastercard/flow/pull/326)
### Other Changes
* Preserving execution reports from branches by [@therealryan](https://github.com/therealryan) in [#294](https://github.com/Mastercard/flow/pull/294)
* Property test by [@therealryan](https://github.com/therealryan) in [#306](https://github.com/Mastercard/flow/pull/306)
* Avoiding publish collisions by [@therealryan](https://github.com/therealryan) in [#318](https://github.com/Mastercard/flow/pull/318)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.12...v0.0.13

[Changes][v0.0.13]


<a id="v0.0.12"></a>
# [v0.0.12](https://github.com/Mastercard/flow/releases/tag/v0.0.12) - 2023-06-14

<!-- Release notes generated using configuration in .github/release.yml at v0.0.12 -->

## What's Changed
### Enhancements
* Added total debt metric, formatting by [@therealryan](https://github.com/therealryan) in [#230](https://github.com/Mastercard/flow/pull/230)
* Reflecting the case-insensitivity of http headers by [@therealryan](https://github.com/therealryan) in [#275](https://github.com/Mastercard/flow/pull/275)
* Added autonomous actors by [@therealryan](https://github.com/therealryan) in [#281](https://github.com/Mastercard/flow/pull/281)
* Added defensive copy mechanism by [@therealryan](https://github.com/therealryan) in [#282](https://github.com/Mastercard/flow/pull/282)
### Dependencies
* Bump pitest-maven from 1.10.3 to 1.10.4 by [@dependabot](https://github.com/dependabot) in [#183](https://github.com/Mastercard/flow/pull/183)
* Bump pitest-junit5-plugin from 1.1.0 to 1.1.1 by [@dependabot](https://github.com/dependabot) in [#184](https://github.com/Mastercard/flow/pull/184)
* Bump @angular/cli from 15.0.4 to 15.0.5 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#185](https://github.com/Mastercard/flow/pull/185)
* Bump @babel/core from 7.20.7 to 7.20.12 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#186](https://github.com/Mastercard/flow/pull/186)
* Bump babel-loader from 9.1.0 to 9.1.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#188](https://github.com/Mastercard/flow/pull/188)
* Bump actions/download-artifact from 3.0.1 to 3.0.2 by [@dependabot](https://github.com/dependabot) in [#189](https://github.com/Mastercard/flow/pull/189)
* Bump actions/upload-artifact from 3.1.1 to 3.1.2 by [@dependabot](https://github.com/dependabot) in [#190](https://github.com/Mastercard/flow/pull/190)
* Bump actions/setup-node from 3.5.1 to 3.6.0 by [@dependabot](https://github.com/dependabot) in [#191](https://github.com/Mastercard/flow/pull/191)
* Bump actions/checkout from 3.2.0 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#192](https://github.com/Mastercard/flow/pull/192)
* Bump junit-platform-launcher from 1.9.1 to 1.9.2 by [@dependabot](https://github.com/dependabot) in [#200](https://github.com/Mastercard/flow/pull/200)
* Bump pitest-junit5-plugin from 1.1.1 to 1.1.2 by [@dependabot](https://github.com/dependabot) in [#201](https://github.com/Mastercard/flow/pull/201)
* Bump junit-jupiter from 5.9.1 to 5.9.2 by [@dependabot](https://github.com/dependabot) in [#202](https://github.com/Mastercard/flow/pull/202)
* Bump maven-surefire-plugin from 3.0.0-M7 to 3.0.0-M8 by [@dependabot](https://github.com/dependabot) in [#203](https://github.com/Mastercard/flow/pull/203)
* Bump actions/cache from 3.2.2 to 3.2.3 by [@dependabot](https://github.com/dependabot) in [#211](https://github.com/Mastercard/flow/pull/211)
* Bump github/codeql-action from 2.1.37 to 2.1.38 by [@dependabot](https://github.com/dependabot) in [#210](https://github.com/Mastercard/flow/pull/210)
* Bump step-security/harden-runner from 2.0.0 to 2.1.0 by [@dependabot](https://github.com/dependabot) in [#209](https://github.com/Mastercard/flow/pull/209)
* Bump typescript from 4.6.4 to 4.8.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#207](https://github.com/Mastercard/flow/pull/207)
* Bump @types/node from 12.20.55 to 18.11.18 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#205](https://github.com/Mastercard/flow/pull/205)
* Bump @babel/core from 7.20.7 to 7.20.12 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#206](https://github.com/Mastercard/flow/pull/206)
* Bump babel-loader from 9.1.0 to 9.1.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#208](https://github.com/Mastercard/flow/pull/208)
* Bump karma-jasmine-html-reporter from 1.7.0 to 2.0.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#204](https://github.com/Mastercard/flow/pull/204)
* Bump jline.version from 3.21.0 to 3.22.0 by [@dependabot](https://github.com/dependabot) in [#214](https://github.com/Mastercard/flow/pull/214)
* Bump github/codeql-action from 2.1.38 to 2.1.39 by [@dependabot](https://github.com/dependabot) in [#218](https://github.com/Mastercard/flow/pull/218)
* Bump webdrivermanager from 5.3.0 to 5.3.2 by [@dependabot](https://github.com/dependabot) in [#215](https://github.com/Mastercard/flow/pull/215)
* Bump ua-parser-js from 0.7.32 to 0.7.33 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#220](https://github.com/Mastercard/flow/pull/220)
* Bump github/codeql-action from 2.1.39 to 2.2.1 by [@dependabot](https://github.com/dependabot) in [#229](https://github.com/Mastercard/flow/pull/229)
* Bump tslib from 2.4.1 to 2.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#228](https://github.com/Mastercard/flow/pull/228)
* Bump selenium-java from 4.7.2 to 4.8.0 by [@dependabot](https://github.com/dependabot) in [#222](https://github.com/Mastercard/flow/pull/222)
* Bump picocli from 4.7.0 to 4.7.1 by [@dependabot](https://github.com/dependabot) in [#221](https://github.com/Mastercard/flow/pull/221)
* Bump jackson-databind from 2.14.1 to 2.14.2 by [@dependabot](https://github.com/dependabot) in [#224](https://github.com/Mastercard/flow/pull/224)
* Bump http-cache-semantics from 4.1.0 to 4.1.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#235](https://github.com/Mastercard/flow/pull/235)
* Bump pitest-maven from 1.10.4 to 1.11.0 by [@dependabot](https://github.com/dependabot) in [#238](https://github.com/Mastercard/flow/pull/238)
* Bump actions/cache from 3.2.3 to 3.2.4 by [@dependabot](https://github.com/dependabot) in [#242](https://github.com/Mastercard/flow/pull/242)
* Bump @types/node from 18.11.18 to 18.11.19 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#241](https://github.com/Mastercard/flow/pull/241)
* Bump maven-enforcer-plugin from 3.1.0 to 3.2.1 by [@dependabot](https://github.com/dependabot) in [#236](https://github.com/Mastercard/flow/pull/236)
* Bump maven-deploy-plugin from 3.0.0 to 3.1.0 by [@dependabot](https://github.com/dependabot) in [#244](https://github.com/Mastercard/flow/pull/244)
* Bump @types/node from 18.11.19 to 18.13.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#245](https://github.com/Mastercard/flow/pull/245)
* Bump github/codeql-action from 2.2.1 to 2.2.4 by [@dependabot](https://github.com/dependabot) in [#248](https://github.com/Mastercard/flow/pull/248)
* Bump actions/cache from 3.2.4 to 3.2.5 by [@dependabot](https://github.com/dependabot) in [#249](https://github.com/Mastercard/flow/pull/249)
* Bump actions/setup-java from 3.9.0 to 3.10.0 by [@dependabot](https://github.com/dependabot) in [#247](https://github.com/Mastercard/flow/pull/247)
* Bump selenium-java from 4.8.0 to 4.8.1 by [@dependabot](https://github.com/dependabot) in [#252](https://github.com/Mastercard/flow/pull/252)
* Bump maven-surefire-plugin from 3.0.0-M8 to 3.0.0-M9 by [@dependabot](https://github.com/dependabot) in [#253](https://github.com/Mastercard/flow/pull/253)
* Bump @types/node from 18.13.0 to 18.14.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#257](https://github.com/Mastercard/flow/pull/257)
* Bump maven-javadoc-plugin from 3.2.0 to 3.5.0 by [@dependabot](https://github.com/dependabot) in [#254](https://github.com/Mastercard/flow/pull/254)
* Bump pitest-maven from 1.11.0 to 1.11.1 by [@dependabot](https://github.com/dependabot) in [#266](https://github.com/Mastercard/flow/pull/266)
* Bump @babel/core from 7.20.12 to 7.21.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#268](https://github.com/Mastercard/flow/pull/268)
* Bump @types/node from 18.14.0 to 18.14.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#270](https://github.com/Mastercard/flow/pull/270)
* Bump github/codeql-action from 2.2.4 to 2.2.5 by [@dependabot](https://github.com/dependabot) in [#271](https://github.com/Mastercard/flow/pull/271)
* Bump step-security/harden-runner from 2.1.0 to 2.2.0 by [@dependabot](https://github.com/dependabot) in [#272](https://github.com/Mastercard/flow/pull/272)
* Bump actions/cache from 3.2.5 to 3.2.6 by [@dependabot](https://github.com/dependabot) in [#273](https://github.com/Mastercard/flow/pull/273)
* Bump @types/node from 18.14.2 to 18.14.6 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#278](https://github.com/Mastercard/flow/pull/278)
* Bump pitest-maven from 1.11.1 to 1.11.4 by [@dependabot](https://github.com/dependabot) in [#277](https://github.com/Mastercard/flow/pull/277)
### Other Changes
* Added release config by [@therealryan](https://github.com/therealryan) in [#193](https://github.com/Mastercard/flow/pull/193)
* Restored support for node 14.15.1 by [@therealryan](https://github.com/therealryan) in [#194](https://github.com/Mastercard/flow/pull/194)
* Avoiding broken display of mermaid with &lt;details&gt; by [@therealryan](https://github.com/therealryan) in [#196](https://github.com/Mastercard/flow/pull/196)
* Added timeouts for example service discovery by [@therealryan](https://github.com/therealryan) in [#197](https://github.com/Mastercard/flow/pull/197)
* Filled out usage documentation by [@therealryan](https://github.com/therealryan) in [#198](https://github.com/Mastercard/flow/pull/198)
* Fixing mermaid orientation by [@therealryan](https://github.com/therealryan) in [#212](https://github.com/Mastercard/flow/pull/212)
* fixed copypasta by [@therealryan](https://github.com/therealryan) in [#213](https://github.com/Mastercard/flow/pull/213)
* upgraded slf4j by [@therealryan](https://github.com/therealryan) in [#219](https://github.com/Mastercard/flow/pull/219)
* Made black ones appear on grey lines [#265](https://github.com/Mastercard/flow/issues/265) by [@Chaitu-Tatipamula](https://github.com/Chaitu-Tatipamula) in [#274](https://github.com/Mastercard/flow/pull/274)

## New Contributors
* [@Chaitu-Tatipamula](https://github.com/Chaitu-Tatipamula) made their first contribution in [#274](https://github.com/Mastercard/flow/pull/274)

**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.11...v0.0.12

[Changes][v0.0.12]


<a id="v0.0.11"></a>
# [v0.0.11](https://github.com/Mastercard/flow/releases/tag/v0.0.11) - 2023-06-15

## What's Changed
* Bump mockito-core from 4.9.0 to 4.10.0 by [@dependabot](https://github.com/dependabot) in [#160](https://github.com/Mastercard/flow/pull/160)
* Bump selenium-java from 4.7.1 to 4.7.2 by [@dependabot](https://github.com/dependabot) in [#158](https://github.com/Mastercard/flow/pull/158)
* [StepSecurity] Apply security best practices by [@step-security-bot](https://github.com/step-security-bot) in [#161](https://github.com/Mastercard/flow/pull/161)
* Bump mockito-core from 4.10.0 to 4.11.0 by [@dependabot](https://github.com/dependabot) in [#164](https://github.com/Mastercard/flow/pull/164)
* Bump ossf/scorecard-action from 2.0.6 to 2.1.2 by [@dependabot](https://github.com/dependabot) in [#162](https://github.com/Mastercard/flow/pull/162)
* Bump actions/cache from 1.1.2 to 3.2.2 by [@dependabot](https://github.com/dependabot) in [#163](https://github.com/Mastercard/flow/pull/163)
* Bump rxjs from 6.6.7 to 7.8.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#165](https://github.com/Mastercard/flow/pull/165)
* Bump jasmine-core from 3.8.0 to 4.5.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#166](https://github.com/Mastercard/flow/pull/166)
* Bump tslib from 2.4.0 to 2.4.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#167](https://github.com/Mastercard/flow/pull/167)
* Bump karma-coverage from 2.0.3 to 2.2.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#169](https://github.com/Mastercard/flow/pull/169)
* Bump karma from 6.3.20 to 6.4.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#168](https://github.com/Mastercard/flow/pull/168)
* Simplified dependabot config, restricted permissions that weren't cau… by [@therealryan](https://github.com/therealryan) in [#170](https://github.com/Mastercard/flow/pull/170)
* Bump @types/jasmine from 3.8.2 to 4.3.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#171](https://github.com/Mastercard/flow/pull/171)
* Bump karma-jasmine from 4.0.2 to 5.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#172](https://github.com/Mastercard/flow/pull/172)
* Bump @babel/core from 7.19.6 to 7.20.7 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#175](https://github.com/Mastercard/flow/pull/175)
* Bump babel-loader from 8.2.5 to 9.1.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#174](https://github.com/Mastercard/flow/pull/174)
* Bump @angular/cli from 14.2.6 to 15.0.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#173](https://github.com/Mastercard/flow/pull/173)
* Bump karma-jasmine-html-reporter from 1.7.0 to 2.0.0 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#178](https://github.com/Mastercard/flow/pull/178)
* Bump @types/node from 12.20.55 to 18.11.18 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#181](https://github.com/Mastercard/flow/pull/181)
* Bump typescript from 4.6.4 to 4.8.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#179](https://github.com/Mastercard/flow/pull/179)
* Fixed model build for dependencies, added static propagation by [@therealryan](https://github.com/therealryan) in [#177](https://github.com/Mastercard/flow/pull/177)
* Allowed release job to write the updated poms by [@therealryan](https://github.com/therealryan) in [#182](https://github.com/Mastercard/flow/pull/182)

## New Contributors
* [@step-security-bot](https://github.com/step-security-bot) made their first contribution in [#161](https://github.com/Mastercard/flow/pull/161)

**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.10...v0.0.11

[Changes][v0.0.11]


<a id="v0.0.10"></a>
# [v0.0.10](https://github.com/Mastercard/flow/releases/tag/v0.0.10) - 2023-06-15

## What's Changed
* Handling byte arrays through jackson serialisation by [@therealryan](https://github.com/therealryan) in [#157](https://github.com/Mastercard/flow/pull/157)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.9...v0.0.10

[Changes][v0.0.10]


<a id="v0.0.9"></a>
# [v0.0.9](https://github.com/Mastercard/flow/releases/tag/v0.0.9) - 2023-06-15

## Enhancements
* Improving http message robustness by [@therealryan](https://github.com/therealryan) in [#143](https://github.com/Mastercard/flow/pull/143)
* Encoded byte arrays usefully by [@therealryan](https://github.com/therealryan) in [#156](https://github.com/Mastercard/flow/pull/156)

## Dependencies
* Bump selenium-java from 4.5.3 to 4.6.0 by [@dependabot](https://github.com/dependabot) in [#132](https://github.com/Mastercard/flow/pull/132)
* Bump webdrivermanager from 5.3.0 to 5.3.1 by [@dependabot](https://github.com/dependabot) in [#135](https://github.com/Mastercard/flow/pull/135)
* Bump picocli from 4.6.3 to 4.7.0 by [@dependabot](https://github.com/dependabot) in [#133](https://github.com/Mastercard/flow/pull/133)
* Bump maven-release-plugin from 3.0.0-M6 to 3.0.0-M7 by [@dependabot](https://github.com/dependabot) in [#136](https://github.com/Mastercard/flow/pull/136)
* Revert "Bump webdrivermanager from 5.3.0 to 5.3.1" by [@therealryan](https://github.com/therealryan) in [#137](https://github.com/Mastercard/flow/pull/137)
* Bump pitest-maven from 1.9.9 to 1.9.10 by [@dependabot](https://github.com/dependabot) in [#139](https://github.com/Mastercard/flow/pull/139)
* Bump jackson-databind from 2.14.0-rc3 to 2.14.0 by [@dependabot](https://github.com/dependabot) in [#140](https://github.com/Mastercard/flow/pull/140)
* Bump loader-utils from 2.0.3 to 2.0.4 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#142](https://github.com/Mastercard/flow/pull/142)
* Bump pitest-maven from 1.9.10 to 1.9.11 by [@dependabot](https://github.com/dependabot) in [#144](https://github.com/Mastercard/flow/pull/144)
* Bump jackson-databind from 2.14.0 to 2.14.1 by [@dependabot](https://github.com/dependabot) in [#148](https://github.com/Mastercard/flow/pull/148)
* Bump engine.io from 6.2.0 to 6.2.1 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#147](https://github.com/Mastercard/flow/pull/147)
* Bump mockito-core from 4.8.1 to 4.9.0 by [@dependabot](https://github.com/dependabot) in [#146](https://github.com/Mastercard/flow/pull/146)
* Bump selenium-java from 4.6.0 to 4.7.0 by [@dependabot](https://github.com/dependabot) in [#152](https://github.com/Mastercard/flow/pull/152)
* Bump selenium-java from 4.7.0 to 4.7.1 by [@dependabot](https://github.com/dependabot) in [#155](https://github.com/Mastercard/flow/pull/155)
* Bump really-executable-jar-maven-plugin from 1.5.0 to 2.0.0 by [@dependabot](https://github.com/dependabot) in [#154](https://github.com/Mastercard/flow/pull/154)
* Updated pitest by [@therealryan](https://github.com/therealryan) in [#153](https://github.com/Mastercard/flow/pull/153)

## What's Changed
* Documentation tweaks by [@therealryan](https://github.com/therealryan) in [#138](https://github.com/Mastercard/flow/pull/138)
* fixed copypasta by [@therealryan](https://github.com/therealryan) in [#150](https://github.com/Mastercard/flow/pull/150)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.8...v0.0.9

[Changes][v0.0.9]


<a id="v0.0.8"></a>
# [v0.0.8](https://github.com/Mastercard/flow/releases/tag/v0.0.8) - 2023-06-15

## Enhancements
* Coppice UI tweaks by [@therealryan](https://github.com/therealryan) in [#112](https://github.com/Mastercard/flow/pull/112)
* Added programmatic assertion filter by [@therealryan](https://github.com/therealryan) in [#116](https://github.com/Mastercard/flow/pull/116)
* Disregarding result tags in model diff by [@therealryan](https://github.com/therealryan) in [#117](https://github.com/Mastercard/flow/pull/117)
* Added message search by [@therealryan](https://github.com/therealryan) in [#121](https://github.com/Mastercard/flow/pull/121)
* Report basis hoist by [@therealryan](https://github.com/therealryan) in [#122](https://github.com/Mastercard/flow/pull/122)
* Occulted flows by [@therealryan](https://github.com/therealryan) in [#123](https://github.com/Mastercard/flow/pull/123)
* Dependency inclusion by [@therealryan](https://github.com/therealryan) in [#127](https://github.com/Mastercard/flow/pull/127)

## Dependencies
* Bump pitest-junit5-plugin from 1.0.0 to 1.1.0 by [@dependabot](https://github.com/dependabot) in [#109](https://github.com/Mastercard/flow/pull/109)
* Bump selenium-java from 4.4.0 to 4.5.0 by [@dependabot](https://github.com/dependabot) in [#111](https://github.com/Mastercard/flow/pull/111)
* Not sure why dependabot isn't doing this, but :shrug: by [@therealryan](https://github.com/therealryan) in [#113](https://github.com/Mastercard/flow/pull/113)
* Bump pitest-maven from 1.9.5 to 1.9.7 by [@dependabot](https://github.com/dependabot) in [#114](https://github.com/Mastercard/flow/pull/114)
* Bump jackson-databind from 2.14.0-rc1 to 2.14.0-rc2 by [@dependabot](https://github.com/dependabot) in [#119](https://github.com/Mastercard/flow/pull/119)
* Bump pitest-maven from 1.9.7 to 1.9.8 by [@dependabot](https://github.com/dependabot) in [#120](https://github.com/Mastercard/flow/pull/120)
* Bump selenium-java from 4.5.0 to 4.5.2 by [@dependabot](https://github.com/dependabot) in [#125](https://github.com/Mastercard/flow/pull/125)
* Bump mockito-core from 4.8.0 to 4.8.1 by [@dependabot](https://github.com/dependabot) in [#124](https://github.com/Mastercard/flow/pull/124)
* Bump maven-shade-plugin from 3.4.0 to 3.4.1 by [@dependabot](https://github.com/dependabot) in [#128](https://github.com/Mastercard/flow/pull/128)
* Bump jackson-databind from 2.14.0-rc2 to 2.14.0-rc3 by [@dependabot](https://github.com/dependabot) in [#129](https://github.com/Mastercard/flow/pull/129)
* Bump pitest-maven from 1.9.8 to 1.9.9 by [@dependabot](https://github.com/dependabot) in [#131](https://github.com/Mastercard/flow/pull/131)
* Bump selenium-java from 4.5.2 to 4.5.3 by [@dependabot](https://github.com/dependabot) in [#130](https://github.com/Mastercard/flow/pull/130)

## What's Changed
* Fixed sonar-identified potential NPEs by [@therealryan](https://github.com/therealryan) in [#115](https://github.com/Mastercard/flow/pull/115)
* Added manual test and mutation trigger by [@therealryan](https://github.com/therealryan) in [#118](https://github.com/Mastercard/flow/pull/118)
* yarn upgrade and report naming by [@therealryan](https://github.com/therealryan) in [#126](https://github.com/Mastercard/flow/pull/126)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.7...v0.0.8

[Changes][v0.0.8]


<a id="v0.0.7"></a>
# [v0.0.7](https://github.com/Mastercard/flow/releases/tag/v0.0.7) - 2023-06-15

## What's Changed
* Filter UI tweak by [@therealryan](https://github.com/therealryan) in [#108](https://github.com/Mastercard/flow/pull/108)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.6...v0.0.7

[Changes][v0.0.7]


<a id="v0.0.6"></a>
# [v0.0.6](https://github.com/Mastercard/flow/releases/tag/v0.0.6) - 2023-06-15

## Enhancements
* Made the filter gui more accessible to downstream code by [@therealryan](https://github.com/therealryan) in [#102](https://github.com/Mastercard/flow/pull/102)
* Fixed logging of system actors by [@therealryan](https://github.com/therealryan) in [#106](https://github.com/Mastercard/flow/pull/106)

## Dependencies
* Bump javassist from 3.29.1-GA to 3.29.2-GA by [@dependabot](https://github.com/dependabot) in [#100](https://github.com/Mastercard/flow/pull/100)
* Bump maven-shade-plugin from 3.3.0 to 3.4.0 by [@dependabot](https://github.com/dependabot) in [#101](https://github.com/Mastercard/flow/pull/101)
* Bump junit-jupiter from 5.9.0 to 5.9.1 by [@dependabot](https://github.com/dependabot) in [#103](https://github.com/Mastercard/flow/pull/103)
* Bump junit-platform-launcher from 1.9.0 to 1.9.1 by [@dependabot](https://github.com/dependabot) in [#105](https://github.com/Mastercard/flow/pull/105)

## What's Changed
* Added javadoc links by [@therealryan](https://github.com/therealryan) in [#98](https://github.com/Mastercard/flow/pull/98)
* Added scan for sysout usage by [@therealryan](https://github.com/therealryan) in [#107](https://github.com/Mastercard/flow/pull/107)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.5...v0.0.6

[Changes][v0.0.6]


<a id="v0.0.5"></a>
# [v0.0.5](https://github.com/Mastercard/flow/releases/tag/v0.0.5) - 2023-06-15

## Enhancements
* Model tag validation fix by [@therealryan](https://github.com/therealryan) in [#89](https://github.com/Mastercard/flow/pull/89)
* Headless coppice by [@therealryan](https://github.com/therealryan) in [#90](https://github.com/Mastercard/flow/pull/90)

## Dependencies
* Bump jackson-databind from 2.13.3 to 2.13.4 by [@dependabot](https://github.com/dependabot) in [#92](https://github.com/Mastercard/flow/pull/92)
* Bump mockito-core from 4.6.1 to 4.7.0 by [@dependabot](https://github.com/dependabot) in [#95](https://github.com/Mastercard/flow/pull/95)
* Bump selenium-java from 4.3.0 to 4.4.0 by [@dependabot](https://github.com/dependabot) in [#94](https://github.com/Mastercard/flow/pull/94)
* Bump junit-jupiter from 5.8.2 to 5.9.0 by [@dependabot](https://github.com/dependabot) in [#97](https://github.com/Mastercard/flow/pull/97)
* Bump mockito-core from 4.7.0 to 4.8.0 by [@dependabot](https://github.com/dependabot) in [#96](https://github.com/Mastercard/flow/pull/96)

## What's Changed
* Added maven central badge by [@therealryan](https://github.com/therealryan) in [#87](https://github.com/Mastercard/flow/pull/87)
* Added link to maven search by [@therealryan](https://github.com/therealryan) in [#88](https://github.com/Mastercard/flow/pull/88)
* Usage updates by [@therealryan](https://github.com/therealryan) in [#79](https://github.com/Mastercard/flow/pull/79)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.4...v0.0.5

[Changes][v0.0.5]


<a id="v0.0.4"></a>
# [v0.0.4](https://github.com/Mastercard/flow/releases/tag/v0.0.4) - 2023-06-15

## What's Changed
* Add release artifact signing profile by [@therealryan](https://github.com/therealryan) in [#86](https://github.com/Mastercard/flow/pull/86)


**Full Changelog**: https://github.com/Mastercard/flow/compare/v0.0.3...v0.0.4

[Changes][v0.0.4]


<a id="v0.0.3"></a>
# [v0.0.3](https://github.com/Mastercard/flow/releases/tag/v0.0.3) - 2023-06-15

## Enhancements

## Dependencies
* Bump maven-resources-plugin from 3.2.0 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#62](https://github.com/Mastercard/flow/pull/62)
* Bump maven-shade-plugin from 3.2.4 to 3.3.0 by [@dependabot](https://github.com/dependabot) in [#61](https://github.com/Mastercard/flow/pull/61)
* Bump jackson-databind from 2.13.2.1 to 2.13.3 by [@dependabot](https://github.com/dependabot) in [#59](https://github.com/Mastercard/flow/pull/59)
* Bump maven-antrun-plugin from 3.0.0 to 3.1.0 by [@dependabot](https://github.com/dependabot) in [#58](https://github.com/Mastercard/flow/pull/58)
* bumped version of java-diff-utils by [@therealryan](https://github.com/therealryan) in [#64](https://github.com/Mastercard/flow/pull/64)
* Bump terser from 5.7.1 to 5.14.2 in /report/report-ng by [@dependabot](https://github.com/dependabot) in [#68](https://github.com/Mastercard/flow/pull/68)
* Bump slf4j-simple from 1.7.32 to 2.0.0 by [@dependabot](https://github.com/dependabot) in [#70](https://github.com/Mastercard/flow/pull/70)
* Bump javassist from 3.28.0-GA to 3.29.1-GA by [@dependabot](https://github.com/dependabot) in [#71](https://github.com/Mastercard/flow/pull/71)
* Bump assertj-swing-junit from 3.9.2 to 3.17.1 by [@dependabot](https://github.com/dependabot) in [#72](https://github.com/Mastercard/flow/pull/72)
* Revert "Bump assertj-swing-junit from 3.9.2 to 3.17.1" by [@therealryan](https://github.com/therealryan) in [#75](https://github.com/Mastercard/flow/pull/75)
* Revert "Revert "Bump assertj-swing-junit from 3.9.2 to 3.17.1"" by [@therealryan](https://github.com/therealryan) in [#76](https://github.com/Mastercard/flow/pull/76)
* Bump webdrivermanager from 5.2.0 to 5.3.0 by [@dependabot](https://github.com/dependabot) in [#73](https://github.com/Mastercard/flow/pull/73)
* Bump maven-deploy-plugin from 3.0.0-M2 to 3.0.0 by [@dependabot](https://github.com/dependabot) in [#80](https://github.com/Mastercard/flow/pull/80)
* Bump picocli from 4.6.2 to 4.6.3 by [@dependabot](https://github.com/dependabot) in [#83](https://github.com/Mastercard/flow/pull/83)
* Bump pitest-maven from 1.9.4 to 1.9.5 by [@dependabot](https://github.com/dependabot) in [#84](https://github.com/Mastercard/flow/pull/84)
* Bump frontend-maven-plugin from 1.12.0 to 1.12.1 by [@dependabot](https://github.com/dependabot) in [#81](https://github.com/Mastercard/flow/pull/81)
* Angular upgrade by [@therealryan](https://github.com/therealryan) in [#66](https://github.com/Mastercard/flow/pull/66)
* upgraded ngx-marked by [@therealryan](https://github.com/therealryan) in [#67](https://github.com/Mastercard/flow/pull/67)

## What's Changed
* Updated to go to maven central rather than github packages by [@therealryan](https://github.com/therealryan) in [#42](https://github.com/Mastercard/flow/pull/42)
* Added automation to publish test results to pages by [@therealryan](https://github.com/therealryan) in [#43](https://github.com/Mastercard/flow/pull/43)
* Avoided fails and corrected schedule by [@therealryan](https://github.com/therealryan) in [#44](https://github.com/Mastercard/flow/pull/44)
* yaml is fun by [@therealryan](https://github.com/therealryan) in [#45](https://github.com/Mastercard/flow/pull/45)
* inlined publish - the inter-workflow link didn't seem to work by [@therealryan](https://github.com/therealryan) in [#46](https://github.com/Mastercard/flow/pull/46)
* only publish on main by [@therealryan](https://github.com/therealryan) in [#47](https://github.com/Mastercard/flow/pull/47)
* Linked jobs by [@therealryan](https://github.com/therealryan) in [#48](https://github.com/Mastercard/flow/pull/48)
* Added links to build artifacts by [@therealryan](https://github.com/therealryan) in [#49](https://github.com/Mastercard/flow/pull/49)
* more intelligent artifact management by [@therealryan](https://github.com/therealryan) in [#50](https://github.com/Mastercard/flow/pull/50)
* Copyright by [@therealryan](https://github.com/therealryan) in [#51](https://github.com/Mastercard/flow/pull/51)
* changed ingestion dir to accomodate latest symlink by [@therealryan](https://github.com/therealryan) in [#52](https://github.com/Mastercard/flow/pull/52)
* Fixed links to project root by [@therealryan](https://github.com/therealryan) in [#53](https://github.com/Mastercard/flow/pull/53)
* Added manual index job by [@therealryan](https://github.com/therealryan) in [#54](https://github.com/Mastercard/flow/pull/54)
* Tolerate fails by [@therealryan](https://github.com/therealryan) in [#55](https://github.com/Mastercard/flow/pull/55)
* removed mention of transaction by [@therealryan](https://github.com/therealryan) in [#56](https://github.com/Mastercard/flow/pull/56)
* Replaced manual diagram with mermaid generated from test data by [@therealryan](https://github.com/therealryan) in [#57](https://github.com/Mastercard/flow/pull/57)
* Added dependency structure diagrams by [@therealryan](https://github.com/therealryan) in [#63](https://github.com/Mastercard/flow/pull/63)
* Correcting code markup by [@therealryan](https://github.com/therealryan) in [#65](https://github.com/Mastercard/flow/pull/65)
* Fixing version by [@therealryan](https://github.com/therealryan) in [#69](https://github.com/Mastercard/flow/pull/69)
* Fixed logging by [@therealryan](https://github.com/therealryan) in [#77](https://github.com/Mastercard/flow/pull/77)
* Complying with sonatype requirements by [@therealryan](https://github.com/therealryan) in [#78](https://github.com/Mastercard/flow/pull/78)
* tweaks for release build by [@therealryan](https://github.com/therealryan) in [#85](https://github.com/Mastercard/flow/pull/85)


**Full Changelog**: https://github.com/Mastercard/flow/compare/0.0.1...v0.0.3

[Changes][v0.0.3]


[v1.1.12]: https://github.com/Mastercard/flow/compare/v1.1.11...v1.1.12
[v1.1.11]: https://github.com/Mastercard/flow/compare/v1.1.9...v1.1.11
[v1.1.9]: https://github.com/Mastercard/flow/compare/v1.1.6...v1.1.9
[v1.1.6]: https://github.com/Mastercard/flow/compare/v1.1.5...v1.1.6
[v1.1.5]: https://github.com/Mastercard/flow/compare/v1.1.4...v1.1.5
[v1.1.4]: https://github.com/Mastercard/flow/compare/v1.1.2...v1.1.4
[v1.1.2]: https://github.com/Mastercard/flow/compare/v1.0.0...v1.1.2
[v1.0.0]: https://github.com/Mastercard/flow/compare/v0.0.16...v1.0.0
[v0.0.16]: https://github.com/Mastercard/flow/compare/v0.0.15...v0.0.16
[v0.0.15]: https://github.com/Mastercard/flow/compare/v0.0.14...v0.0.15
[v0.0.14]: https://github.com/Mastercard/flow/compare/v0.0.13...v0.0.14
[v0.0.13]: https://github.com/Mastercard/flow/compare/v0.0.12...v0.0.13
[v0.0.12]: https://github.com/Mastercard/flow/compare/v0.0.11...v0.0.12
[v0.0.11]: https://github.com/Mastercard/flow/compare/v0.0.10...v0.0.11
[v0.0.10]: https://github.com/Mastercard/flow/compare/v0.0.9...v0.0.10
[v0.0.9]: https://github.com/Mastercard/flow/compare/v0.0.8...v0.0.9
[v0.0.8]: https://github.com/Mastercard/flow/compare/v0.0.7...v0.0.8
[v0.0.7]: https://github.com/Mastercard/flow/compare/v0.0.6...v0.0.7
[v0.0.6]: https://github.com/Mastercard/flow/compare/v0.0.5...v0.0.6
[v0.0.5]: https://github.com/Mastercard/flow/compare/v0.0.4...v0.0.5
[v0.0.4]: https://github.com/Mastercard/flow/compare/v0.0.3...v0.0.4
[v0.0.3]: https://github.com/Mastercard/flow/tree/v0.0.3

<!-- Generated by https://github.com/rhysd/changelog-from-release v3.9.1 -->
