# Sistema de Inventário de Ativos

## Descrição

Sistema de Inventário de Ativos desenvolvido com Java e Spring Boot para
gerenciamento de equipamentos de TI, incluindo notebooks, desktops,
servidores, switches, roteadores, impressoras, celulares e licenças.

## Tecnologias

-   Java 21
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   Spring Validation
-   MySQL
-   Lombok

## Funcionalidades

-   Cadastro de ativos
-   Consulta de ativos
-   Atualização de ativos
-   Exclusão de ativos
-   Controle de status
-   Controle de localização
-   Controle de responsáveis
-   Registro de patrimônio e número de série

## Estrutura do Projeto

``` text
src/main/java/com/gui/inventario
├── controller
├── dto
├── entity
├── enums
├── repository
├── service
└── InventarioApplication.java
```

## Modelo de Dados

### Ativo

  Campo           Tipo
  --------------- ------------
  id              Long
  nome            String
  tipo            Enum
  numeroSerie     String
  patrimonio      String
  marca           String
  modelo          String
  status          Enum
  localizacao     String
  responsavel     String
  dataAquisicao   LocalDate
  valor           BigDecimal
  observacoes     String

## Tipos de Ativos

-   NOTEBOOK
-   DESKTOP
-   SERVIDOR
-   SWITCH
-   ROTEADOR
-   IMPRESSORA
-   CELULAR
-   LICENCA
-   OUTRO

## Status dos Ativos

-   ATIVO
-   EM_MANUTENCAO
-   DESCARTADO
-   EM_ESTOQUE
-   EXTRAVIADO

## Endpoints

### Criar Ativo

``` http
POST /api/ativos
```

### Listar Ativos

``` http
GET /api/ativos
```

### Buscar Ativo por ID

``` http
GET /api/ativos/{id}
```

### Atualizar Ativo

``` http
PUT /api/ativos/{id}
```

### Excluir Ativo

``` http
DELETE /api/ativos/{id}
```

## Exemplo de Requisição

``` json
{
  "nome": "Notebook Dell Latitude",
  "tipo": "NOTEBOOK",
  "numeroSerie": "ABC123456",
  "patrimonio": "PAT-0001",
  "marca": "Dell",
  "modelo": "Latitude 5420",
  "status": "ATIVO",
  "localizacao": "Setor Administrativo",
  "responsavel": "Guilherme",
  "dataAquisicao": "2026-06-21",
  "valor": 4500.00,
  "observacoes": "Equipamento utilizado pela equipe de TI."
}
```

## Configuração

### application.properties

## Melhorias Futuras

-   Autenticação JWT
-   Controle de usuários
-   Perfis ADMIN e OPERADOR
-   Auditoria de alterações
-   Histórico de movimentação
-   Dashboard
-   Relatórios PDF
-   Exportação CSV
-   QR Code para ativos

## Autor

Guilherme Monção