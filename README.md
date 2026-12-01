# API do Acervo de Receitas Culinárias

Spring Boot 3 · Java 17 · Spring Data JPA · MySQL · Validation · SpringDoc (Swagger UI)

## Como executar
1. Inicie o MySQL Server e confira usuário/senha em `src/main/resources/application.properties`
   (o banco `receitas_db` é criado automaticamente).
2. Abra a pasta no IntelliJ IDEA (Open → pom.xml) e execute `ReceitasApplication`.
3. Swagger UI: http://localhost:8080/swagger-ui.html
4. Bruno: Open Collection → pasta `bruno/` → selecione o ambiente `local`.

## Endpoints (`/receitas`)
| Operação | Método e rota | Resposta |
|---|---|---|
| Cadastrar | POST /receitas | 201 Created |
| Listar | GET /receitas | 200 OK |
| Consultar | GET /receitas/{id} | 200 OK |
| Atualizar | PUT /receitas/{id} | 200 OK |
| Excluir | DELETE /receitas/{id} | 204 No Content |

Dados inválidos → 400 Bad Request · Id inexistente → 404 Not Found.

## Validação
O tempo de preparo (em minutos) deve ser um número inteiro maior que zero.

## Exemplo de corpo
```json
{
  "nomeReceita": "Bolo de cenoura",
  "categoria": "Sobremesa",
  "modoPreparo": "Bata no liquidificador as cenouras, os ovos e o óleo. Misture com os secos e asse por 40 minutos.",
  "tempoPreparo": 60
}
```
