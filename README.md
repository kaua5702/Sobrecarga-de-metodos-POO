# Projeto User - Java

Este projeto demonstra conceitos básicos de **Programação Orientada a Objetos (POO)** em Java, como **encapsulamento**, **construtores** e **sobrecarga de métodos**.

## Estrutura do Projeto

- **User.java**: Define a classe `User`, que representa um usuário com `firstname` e `lastname`.  
  - Possui construtor para inicializar os atributos.  
  - Métodos *getters* e *setters* para acessar e modificar os dados.  
  - Métodos `output()` sobrecarregados para exibir o nome em diferentes formatos.  

- **Main.java**: Classe principal que instancia objetos `User` e demonstra o uso dos métodos.

## Funcionalidades

- Criar um usuário com nome e sobrenome.  
- Alterar os dados do usuário com *setters*.  
- Obter os dados com *getters*.  
- Exibir o nome completo em maiúsculas.  
- Exibir apenas o primeiro nome, dependendo do parâmetro passado.

## Exemplo de Uso

```java
public class Main {
    public static void main(String[] args) {
        User userA = new User("Kauã", "Biscotto");

        // Exibe nome completo em maiúsculas
        System.out.println(userA.output());        // KAUÃ BISCOTTO

        // Exibe apenas o primeiro nome
        System.out.println(userA.output(false));   // Kauã
    }
}
```

## Conceitos Usados
- Encapsulamento: atributos privados com acesso controlado por getters e setters.
- Construtores: inicializam objetos com valores específicos.
- Sobrecarga de métodos: dois métodos output com assinaturas diferentes.
- Boas práticas: código organizado e reutilizável.
