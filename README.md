# PeerShare
Distributed content sharing application  
Distributed Systems (CS4262) - Group Project

## How to build
1. Close repository  
```
git clone https://github.com/grydtech/peershare
```
2. Build application  
```
mvn clean build
```
3. Run application by providing base path where files located  
```
FILE_STORE_BASE={enter location here} java -jar {path to jar file}
```
4. Sample run command (Use current directory as the base)
```
FILE_STORE_BASE=./ java -jar target/peershare-1.0-SNAPSHOT.jar
```
