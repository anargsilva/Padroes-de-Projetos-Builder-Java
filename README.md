Padrões de Projeto em Java

Este repositório foi criado para registrar meus estudos sobre Padrões de Projeto (Design Patterns) utilizando Java.

Estou estudando como esses padrões podem ajudar a escrever códigos mais organizados, reutilizáveis, flexíveis e fáceis de manter.

🎯 Objetivo

Meu objetivo é compreender não apenas como implementar cada padrão, mas principalmente:

Entender qual problema cada padrão resolve;
Identificar quando utilizar cada padrão;
Compreender a estrutura e o funcionamento do código;
Aplicar os conceitos de Orientação a Objetos;
Desenvolver soluções mais organizadas e escaláveis.
🧩 Padrões estudados
Builder

O padrão Builder permite construir objetos de forma gradual, especialmente quando uma classe possui vários atributos.

Estou estudando duas formas de implementação:

Builder dentro da própria classe;
Builder em uma classe separada.

Exemplo:

Computador computador = ComputadorBuilder.builder()
        .marca("Samsung")
        .placaVideo("GNA")
        .memoriaRAM(16)
        .build();

O objetivo é entender conceitos como:

builder();
build();
return this;
Encadeamento de métodos (Method Chaining);
Separação entre construção e objeto final.
🚀 Próximos estudos

Este repositório continuará sendo atualizado conforme eu avançar nos estudos de Design Patterns em Java.

A ideia é transformar cada novo padrão estudado em exemplos práticos, facilitando minha evolução e servindo também como material de consulta.

📌 Tecnologias

Java
Orientação a Objetos
Design Patterns
IntelliJ IDEA

Este projeto faz parte da minha jornada de aprendizado e evolução no desenvolvimento de software.
