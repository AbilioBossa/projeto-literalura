package com.literalura.literalura.service;

public class ConsumoAPI {
    public String obterDados(String endereco){

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();

        try{

            HttpResponse<String> response =
                    client.send(request,HttpResponse.BodyHandlers.ofString());

            return response.body();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}

