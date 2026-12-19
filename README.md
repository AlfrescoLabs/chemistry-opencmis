# Apache Chemistry OpenCMIS

OpenCMIS is a collection of Java libraries, frameworks and tools around the CMIS (Content Management Interoperability Services) specification.

**THIS PROJECT SPECIFICALLY TARGETS PROVIDING THE CMIS WORKBENCH.**

_It does not build the following modules:_
* chemistry-opencmis-android
* chemistry-opencmis-bridge
* chemistry-opencmis-dist
* chemistry-opencmis-osgi
* chemistry-opencmis-server

## Supported Specifications

OpenCMIS supports the following CMIS specification versions:

- [CMIS 1.0](http://docs.oasis-open.org/cmis/CMIS/v1.0/cmis-spec-v1.0.html)
- [CMIS 1.1](http://docs.oasis-open.org/cmis/CMIS/v1.1/CMIS-v1.1.html)

## Building OpenCMIS

You can build OpenCMIS with Maven:

```bash
mvn clean install
```

### Requirements

- Maven 3.5 or higher
- Java 21 or higher

### Building the Workbench Only

To build just the CMIS Workbench (excluding unnecessary modules):

```bash
mvn clean install -pl chemistry-opencmis-workbench/chemistry-opencmis-workbench
```

## Modernization

This project has been modernized to use Java 21 features:

- **Phase 1**: Dependency updates (SLF4J 2.0, Log4j2 2.23.1, Groovy 3.0, CXF 3.6)
- **Phase 2**: Java 21 modernization (pattern matching, var keyword, switch expressions)
- **Phase 3**: Advanced features (Stream API, Records, Optional, text blocks) - in progress

See the `modern/p1` tag for Phase 1 & 2 completion.

## Releases

Binary releases are available on the [GitHub Releases](https://github.com/Alfresco/alfresco-webdav-server/releases) page.

Artifacts include:
- JAR file
- Sources JAR
- ZIP bundle with scripts and dependencies
- Mac app package

## License

Collective work: Copyright 2010-2019 The Apache Software Foundation.

Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements. See the NOTICE file distributed with this work for additional information regarding copyright ownership. The ASF licenses this file to You under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with the License. You may obtain a copy of the License at:

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions and limitations under the License.

## Dependencies with Weak Copyleft or Dual Licenses

OpenCMIS uses some libraries with open source licenses that require reciprocal licensing when modified. These libraries are included in unmodified binary form and can be redistributed under terms that are compatible with the Apache License.

Some libraries used by OpenCMIS are dual-licensed under different open source licenses. These libraries are redistributed under the license whose terms are compatible with the Apache License.

See the LICENSE file included in all Apache Chemistry OpenCMIS packages for full licensing details.

See the THIRD-PARTY_LICENSES file the list of the dependencies included and their licenses.
