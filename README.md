# Golden Raspberry Awards

API que lê a lista de filmes do Golden Raspberry Awards e mostra os produtores com o maior e o menor intervalo entre dois prêmios.

## Back-end

Precisa só do Java 21. O banco é o H2 em memória e o Maven já vem junto no projeto (`mvnw`), então não tem nada para instalar.

### Como rodar

```bash
cd backend
./mvnw spring-boot:run
```

Quando a aplicação sobe, ela lê o arquivo `backend/src/main/resources/movielist.csv` e salva os filmes no banco.

Depois é só acessar:

```
GET http://localhost:8080/producers/award-intervals
```

Para usar outro CSV, passe o caminho do arquivo:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--movies.csv-path=file:/caminho/do/arquivo.csv
```

### Como rodar os testes

```bash
cd backend
./mvnw test
```

No Windows, troque `./mvnw` por `mvnw.cmd`.
