Visão Geral



O Sistema de Sentinela de Preços (SSP) é um microserviço desenvolvido em Java 21 com Spring Boot 3.4 responsável por monitorar variações de preços de produtos cadastrados.



O sistema permite que o usuário defina um preço alvo para um produto e automatiza o processo de monitoramento, registrando o histórico de preços e identificando quando o valor desejado é atingido.

#

O SSP resolve esse problema ao:



Permitir cadastro de produtos com preço alvo,



Registrar histórico de preços,



Automatizar verificações periódicas,



Identificar quando o preço alvo é atingido,



Persistir todos os dados em banco PostgreSQL.

#

Tecnologias Utilizadas:



Java 21



Spring Boot 3.4



PostgreSQL



Docker



Maven



JPA / Hibernate



Swagger (OpenAPI)

#

🐳 Guia de Setup via Docker



1. Clonar o projeto



git clone https://github.com/seuusuario/ssp.git



 Acessar a raíz do projeto: cd ssp

#

2. Subir o banco de dados PostgreSQL



Na raiz do projeto:



docker compose up -d



Verifique se o container está rodando:



docker ps



O PostgreSQL estará disponível na porta:



localhost:5432

#

3. Rodar a aplicação



Pelo terminal:



./mvnw spring-boot:run


#
A aplicação ficará disponível em:



http://localhost:8080

#


Endpoints da API (via Postman) :



🟢 Criar Produto



POST http://localhost:8080/product



JSON de Exemplo:



{
"name": "Iphone xr",
"url": "https://loja.com/iiphonexr",
"targetPrice": 3500.00,
"notificationEmail": "geo@email.com"
}

#

Exemplo via cURL:



curl -X POST http://localhost:8080/product \
-H "Content-Type: application/json" \
-d '{
"name": "Iphone xr",
"url": "https://loja.com/iphonexr",
"targetPrice": 3500.00,
"notificationEmail": "geo@email.com"
}'