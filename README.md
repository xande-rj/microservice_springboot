# Microserviços de Usuário e Email

Este projeto consiste em dois microserviços Spring Boot que trabalham juntos para registrar usuários e enviar emails de boas-vindas via RabbitMQ.

## Estrutura do Projeto

- `user/`: Microserviço responsável pelo cadastro de usuários.
- `email/`: Microserviço responsável pelo envio de emails.

## Microserviço de Usuário (`user`)

### Funcionalidades
- Exposição de uma API REST para criar novos usuários.
- Após o cadastro, publica uma mensagem em uma fila RabbitMQ contendo os dados necessários para o email de boas-vindas.

### Endpoints
- `POST /user`: Recebe um objeto `userCreatedDTO` no corpo da requisição para criar um usuário.
  - Retorna `201 Created` com os dados do usuário criado.

### Fluxo
1. O cliente envia uma requisição `POST` para `/user` com os dados do usuário (nome, email, etc.).
2. O `userController` valida os dados e chama o `userService` para salvar o usuário.
3. Após salvar, o `userService` chama o `userProducer` para enviar uma mensagem RabbitMQ.
4. O `userProducer` converte o objeto `userModel` em um `emailDTO` e o envia para a fila configurada (`broker.queue.email.name`).

### Tecnologias
- Spring Boot
- Spring Data JPA
- RabbitMQ (via Spring AMQP)
- Validação (Jakarta Validation)

## Microserviço de Email (`email`)

### Funcionalidades
- Consome mensagens da fila RabbitMQ contendo dados de email.
- Envia um email simples usando o JavaMailSender.
- Atualiza o status do email (enviado ou erro) no banco de dados.

### Componentes
- `emailConsumer`: Classe anotada com `@RabbitListener` que escuta a fila e chama o `emailService`.
- `emailService`: Contém a lógica para enviar o email e atualizar o status.
- `emailRepository`: Interface JPA para persistência de `emailModel`.
- `emailModel`: Entidade que representa um email a ser enviado (contém ID, destinatário, assunto, texto, data de envio, remetente e status).
- `StatusEmail`: Enum com os possíveis status (`SEND` e `ERRO`).

### Fluxo
1. O `emailConsumer` recebe uma mensagem do tipo `emailDTO` da fila RabbitMQ.
2. Converte o `emailDTO` em um `emailModel` e define o remetente e a data de envio.
3. Chama o `emailService.sendEmail` para enviar o email.
4. O `emailService` tenta enviar o email via `JavaMailSender`.
   - Em caso de sucesso, define o status como `SEND`.
   - Em caso de falha (exceção `MailException`), define o status como `ERRO` e relança a exceção.
5. O `emailModel` (com o status atualizado) é salvo no banco de dados via `emailRepository`.

### Tecnologias
- Spring Boot
- Spring Data JPA
- RabbitMQ (via Spring AMQP)
- JavaMailSender

## Configuração

Amplos microserviços utilizam `application.properties` para configuração. Exemplos de propriedades necessárias:

### user/src/main/resources/application.properties
```properties
# Configurações do RabbitMQ para o produtor de email
broker.queue.email.name=emailQueue
```

### email/src/main/resources/application.properties
```properties
# Configurações do RabbitMQ para o consumidor de email
spring.rabbitmq.queue=emailQueue

# Configurações do JavaMailSender (exemplo para Gmail)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=seuemail@gmail.com
spring.mail.password=sua senha
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Configurações do JPA/Hibernate (exemplo com H2)
spring.datasource.url=jdbc:h2:mem:emaildb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
```

## Como Executar

1. Certifique-se de ter o Docker e o Docker Compose instalados (opcional, para rodar o RabbitMQ e um banco de dados).
2. Cada microserviço pode ser executado independemente com:
   ```bash
   ./mvnw spring-boot:run
   ```
   Ou, se preferir, buildar o JAR e executar:
   ```bash
   ./mvnw clean package
   java -jar target/*.jar
   ```

3. Para testar o fluxo completo:
   - Inicie o RabbitMQ (pode usar `docker run -d -p 5672:5672 -p 15672:15672 rabbitmq:3-management`).
   - Inicie o microserviço de email primeiro (para que ele comece a ouvir a fila).
   - Inicie o microserviço de usuário.
   - Envie uma requisição POST para `http://localhost:8081/user` (ou a porta configurada) com um corpo como:
     ```json
     {
       "name": "Nome do Usuário",
       "email": "usuario@exemplo.com"
       // outros campos conforme o DTO
     }
     ```
   - O usuário será criado e, em seguida, um email será enviado para o endereço fornecido.

## Observações

- Este projeto é um exemplo de arquitetura orientada a eventos usando mensageria.
- Os microserviços são fracamente acoplados: o serviço de usuário não sabe nada sobre o serviço de email, apenas que publica uma mensagem em uma fila.
- O serviço de email é responsável exclusivamente pelo envio de emails e pode ser escalado independentemente.

## Licença

Este projeto está sob a licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.
