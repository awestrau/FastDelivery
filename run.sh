#!/bin/bash
# Compilar todo el código fuente, incluyendo la librería JDBC en el classpath
javac -cp "lib/*:src" -d bin $(find src -name "*.java")

# Ejecutar el programa principal con la librería en el classpath
java -cp "lib/*:bin" com.fastdelivery.Main
