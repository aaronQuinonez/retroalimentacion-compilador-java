#!/usr/bin/env python3
"""Prepara un proyecto Maven para medir mutaciones PIT en las referencias."""
import argparse
from pathlib import Path
from xml.sax.saxutils import escape
import re
import shutil

from repetir import task_bank

POM = """<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>unsa.epis</groupId>
  <artifactId>banco-compilador</artifactId>
  <version>1.0.0</version>
  <properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
  </properties>
  <dependencies>
    <dependency>
      <groupId>junit</groupId><artifactId>junit</artifactId><version>4.13.2</version><scope>test</scope>
    </dependency>
  </dependencies>
  <build><plugins>
    <plugin>
      <groupId>org.apache.maven.plugins</groupId><artifactId>maven-compiler-plugin</artifactId><version>3.13.0</version>
    </plugin>
    <plugin>
      <groupId>org.apache.maven.plugins</groupId><artifactId>maven-surefire-plugin</artifactId><version>3.5.2</version>
    </plugin>
    <plugin>
      <groupId>org.pitest</groupId><artifactId>pitest-maven</artifactId><version>1.17.4</version>
      <configuration>
        <targetClasses>
CLASES
        </targetClasses>
        <targetTests>
PRUEBAS
        </targetTests>
        <outputFormats><param>HTML</param><param>XML</param></outputFormats>
        <timestampedReports>false</timestampedReports>
      </configuration>
    </plugin>
  </plugins></build>
</project>
"""


def relocate(source, root):
    declaration = re.search(r"(?m)^\s*package\s+([A-Za-z_\w.]+)\s*;", source.read_text())
    package = declaration[1].split(".") if declaration else []
    destination = root.joinpath(*package, source.name)
    if destination.exists():
        raise ValueError(f"Archivo duplicado: {destination}")
    destination.parent.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(source, destination)
    return ".".join([*package, source.stem])


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("banco", type=Path)
    parser.add_argument("salida", type=Path)
    parser.add_argument("--suplementaria", type=Path)
    args = parser.parse_args()
    tasks = task_bank(args.banco)
    args.salida.mkdir(parents=True)
    main_src = args.salida / "src/main/java"
    test_src = args.salida / "src/test/java"
    sources = sorted((args.banco / "base/src").rglob("*.java"))
    for source in sources:
        relocate(source, main_src)
    classes = [relocate(task["reference"], main_src) for task in tasks.values()]
    tests = [relocate(task["test"], test_src) for task in tasks.values()]
    if args.suplementaria:
        tests.append(relocate(args.suplementaria, test_src))
    def parameters(values):
        return "\n".join(f"          <param>{escape(value)}</param>" for value in values)

    pom = POM.replace("CLASES", parameters(c + "*" for c in classes))
    (args.salida / "pom.xml").write_text(pom.replace("PRUEBAS", parameters(tests)))
    print(f"{len(classes)} clases objetivo y {len(tests)} archivos de pruebas en {args.salida}")


if __name__ == "__main__":
    main()
