package br.com.TP3.http;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class EntitiesGetClient {

    private static final String ENDPOINT_BASE = "https://apichallenges.eviltester.com/sim/entities";
    private static final String SIMPLEAPI_BASE = "https://apichallenges.eviltester.com/simpleapi";

    public static void main(String[] args) {
        try {
            // Exercício 1: GET para listar todas as entidades
            listarTodasEntidades();

            // Exercício 2: GET de entidades específicas dos IDs 1 a 8
            recuperarEntidadesEspecificas();

            // Exercício 3: GET de entidade inexistente para capturar status 404
            buscarEntidadeInexistente();

            // Exercício 4: GET com parâmetros na URL
            getComParametrosNaUrl();

            // Exercício 5: POST para criar uma nova entidade
            criarNovaEntidade();

            // Exercício 6: GET da entidade recém-criada (ID 11)
            recuperarEntidadeCriada();

            // Exercício 7: POST para atualizar entidade 10 e verificar mudança
            atualizarEntidadeEVerificar();

            // Exercício 8: PUT para atualizar entidade 8
            atualizarEntidadeComPut();

            // Exercício 9: DELETE de entidade válida e verificação com GET
            deletarEntidadeEVerificar();

            // Exercício 10: DELETE inválido em entidade que não pode ser removida
            tentarDeleteInvalido();

            // Exercício 11: OPTIONS para verificar métodos HTTP permitidos
            verificarMetodosPermitidos();

            // Exercício 12: Experimentos com a Simple API
            experimentosComSimpleAPI();

        } catch (IOException e) {
            System.out.println("Erro ao executar requisição: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Exercício 1: GET para listar todas as entidades
    private static void listarTodasEntidades() throws IOException {
        HttpURLConnection conexao = null;
        try {
            URL url = new URL(ENDPOINT_BASE);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            System.out.println("Exercício 1 - Status HTTP: " + conexao.getResponseCode());
            System.out.println("Exercício 1 - Resposta: " + lerResposta(conexao.getInputStream()));
        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 2: GET de entidades específicas dos IDs 1 a 8
    private static void recuperarEntidadesEspecificas() throws IOException {
        for (int id = 1; id <= 8; id++) {
            HttpURLConnection conexao = null;
            try {
                URL url = new URL(ENDPOINT_BASE + "/" + id);
                conexao = (HttpURLConnection) url.openConnection();
                conexao.setRequestMethod("GET");
                conexao.setRequestProperty("Accept", "application/json");

                System.out.println("Exercício 2 - ID " + id + " - Status: " + conexao.getResponseCode());
                System.out.println("Exercício 2 - Resposta: " + lerResposta(conexao.getInputStream()));
            } finally {
                if (conexao != null) {
                    conexao.disconnect();
                }
            }
        }
    }

    // Exercício 3: GET de entidade inexistente para capturar status 404
    private static void buscarEntidadeInexistente() throws IOException {
        HttpURLConnection conexao = null;
        try {
            URL url = new URL(ENDPOINT_BASE + "/13");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 3 - Status HTTP: " + status);
            if (status == 404) {
                System.out.println("Exercício 3 - Entidade não encontrada.");
            }
        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 4: GET com parâmetros na URL
    private static void getComParametrosNaUrl() throws IOException {
        HttpURLConnection conexao = null;
        try {
            String urlFinal = ENDPOINT_BASE + "?categoria=teste&limite=5";
            URL url = new URL(urlFinal);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            System.out.println("Exercício 4 - URL: " + urlFinal);
            System.out.println("Exercício 4 - Status HTTP: " + conexao.getResponseCode());
        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 5: POST para criar uma nova entidade
    private static void criarNovaEntidade() throws IOException {
        HttpURLConnection conexao = null;
        String jsonInput = "{\"name\": \"aluno\"}";
        try {
            URL url = new URL(ENDPOINT_BASE);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setRequestProperty("Accept", "application/json");
            conexao.setDoOutput(true);

            try (DataOutputStream os = new DataOutputStream(conexao.getOutputStream())) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            System.out.println("Exercício 5 - Status HTTP: " + conexao.getResponseCode());
            System.out.println("Exercício 5 - Resposta: " + lerResposta(conexao.getInputStream()));
        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 6: GET da entidade recém-criada (ID 11)
    private static void recuperarEntidadeCriada() throws IOException {
        HttpURLConnection conexao = null;
        try {
            URL url = new URL(ENDPOINT_BASE + "/11");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            System.out.println("Exercício 6 - Status HTTP: " + conexao.getResponseCode());
            System.out.println("Exercício 6 - Conteúdo: " + lerResposta(conexao.getInputStream()));
        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 7: POST para atualizar entidade 10 e verificar mudança
    private static void atualizarEntidadeEVerificar() throws IOException {
        HttpURLConnection conexao = null;
        String jsonInput = "{\"name\": \"atualizado\"}";
        try {
            URL url = new URL(ENDPOINT_BASE + "/10");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setRequestProperty("Accept", "application/json");
            conexao.setDoOutput(true);

            try (DataOutputStream os = new DataOutputStream(conexao.getOutputStream())) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int statusPost = conexao.getResponseCode();
            System.out.println("Exercício 7 - POST Status HTTP: " + statusPost);

            InputStream streamPost;
            if (statusPost >= 200 && statusPost < 300) {
                streamPost = conexao.getInputStream();
            } else {
                streamPost = conexao.getErrorStream();
            }

            System.out.println("Exercício 7 - POST Resposta: " + lerResposta(streamPost));
            conexao.disconnect();

            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            System.out.println("Exercício 7 - GET Status HTTP: " + conexao.getResponseCode());
            System.out.println("Exercício 7 - GET Conteúdo: " + lerResposta(conexao.getInputStream()));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 8: PUT para atualizar entidade 8
    private static void atualizarEntidadeComPut() throws IOException {
        HttpURLConnection conexao = null;
        String jsonInput = "{\"name\": \"entidade_atualizada_put\"}";

        try {
            URL url = new URL(ENDPOINT_BASE + "/8");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("PUT");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setRequestProperty("Accept", "application/json");
            conexao.setDoOutput(true);

            try (DataOutputStream os = new DataOutputStream(conexao.getOutputStream())) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int status = conexao.getResponseCode();
            System.out.println("Exercício 8 - PUT Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 8 - PUT Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 9: DELETE de entidade válida e verificação com GET
    private static void deletarEntidadeEVerificar() throws IOException {
        HttpURLConnection conexao = null;
        try {
            URL url = new URL(ENDPOINT_BASE + "/9");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("DELETE");
            conexao.setRequestProperty("Accept", "application/json");

            int statusDelete = conexao.getResponseCode();
            System.out.println("Exercício 9 - DELETE Status HTTP: " + statusDelete);

            InputStream streamDelete;
            if (statusDelete >= 200 && statusDelete < 300) {
                streamDelete = conexao.getInputStream();
            } else {
                streamDelete = conexao.getErrorStream();
            }

            System.out.println("Exercício 9 - DELETE Resposta: " + lerResposta(streamDelete));
            conexao.disconnect();

            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            int statusGet = conexao.getResponseCode();
            System.out.println("Exercício 9 - GET Status HTTP: " + statusGet);

            if (statusGet == 404) {
                System.out.println("Exercício 9 - Entidade 9 não encontrada após o DELETE.");
            } else {
                System.out.println("Exercício 9 - GET Resposta: " + lerResposta(conexao.getInputStream()));
            }

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 10: DELETE inválido em entidade que não pode ser removida
    private static void tentarDeleteInvalido() throws IOException {
        HttpURLConnection conexao = null;

        try {
            URL url = new URL(ENDPOINT_BASE + "/2");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("DELETE");
            conexao.setRequestProperty("Accept", "application/json");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 10 - DELETE Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 10 - DELETE Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 11: OPTIONS para verificar métodos HTTP permitidos
    private static void verificarMetodosPermitidos() throws IOException {
        HttpURLConnection conexao = null;

        try {
            URL url = new URL(ENDPOINT_BASE);
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("OPTIONS");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 11 - OPTIONS Status HTTP: " + status);

            String metodosPermitidos = conexao.getHeaderField("Allow");
            System.out.println("Exercício 11 - Métodos permitidos (cabeçalho Allow): " + metodosPermitidos);

            if (metodosPermitidos == null || metodosPermitidos.isEmpty()) {
                InputStream stream;
                if (status >= 200 && status < 300) {
                    stream = conexao.getInputStream();
                } else {
                    stream = conexao.getErrorStream();
                }

                String resposta = lerResposta(stream);
                if (!resposta.isEmpty()) {
                    System.out.println("Exercício 11 - Resposta do servidor: " + resposta);
                } else {
                    System.out.println("Exercício 11 - Nenhuma resposta no corpo da mensagem.");
                }
            }

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 12: Experimentos com a Simple API
    private static void experimentosComSimpleAPI() throws IOException {
        System.out.println("\n\n=== EXERCÍCIO 12: SIMPLE API ===\n");

        // 12a: GET todos os itens
        listarTodosOsItens();

        // 12b: Gerar ISBN aleatório
        String isbnGerado = gerarISBNAleatorio();

        // 12c: Criar item com POST usando o ISBN gerado
        if (isbnGerado != null && !isbnGerado.isEmpty()) {
            criarItemComISBN(isbnGerado);
        }

        // 12d: Atualizar item com PUT
        atualizarItemComPut();

        // 12e: Remover item com DELETE
        removerItemComDelete();
    }

    // Exercício 12a: GET todos os itens
    private static void listarTodosOsItens() throws IOException {
        HttpURLConnection conexao = null;

        try {
            URL url = new URL(SIMPLEAPI_BASE + "/items");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 12a - GET todos os itens - Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 12a - Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 12b: Gerar ISBN aleatório
    private static String gerarISBNAleatorio() throws IOException {
        HttpURLConnection conexao = null;

        try {
            URL url = new URL(SIMPLEAPI_BASE + "/randomisbn");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Accept", "application/json");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 12b - Gerar ISBN - Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            String resposta = lerResposta(stream);
            System.out.println("Exercício 12b - ISBN gerado: " + resposta);

            return resposta;

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 12c: Criar item com POST
    private static void criarItemComISBN(String isbn) throws IOException {
        HttpURLConnection conexao = null;
        String jsonInput = "{\"type\": \"book\", \"isbn13\": \"" + isbn + "\", \"price\": 5.99, \"numberinstock\": 5}";

        try {
            URL url = new URL(SIMPLEAPI_BASE + "/items");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setRequestProperty("Accept", "application/json");
            conexao.setDoOutput(true);

            try (DataOutputStream os = new DataOutputStream(conexao.getOutputStream())) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int status = conexao.getResponseCode();
            System.out.println("Exercício 12c - POST criar item - Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 12c - Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 12d: Atualizar item com PUT
    private static void atualizarItemComPut() throws IOException {
        HttpURLConnection conexao = null;
        String jsonInput = "{\"type\": \"book\", \"isbn13\": \"9780123456789\", \"price\": 9.99, \"numberinstock\": 10}";

        try {
            URL url = new URL(SIMPLEAPI_BASE + "/items");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("PUT");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setRequestProperty("Accept", "application/json");
            conexao.setDoOutput(true);

            try (DataOutputStream os = new DataOutputStream(conexao.getOutputStream())) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int status = conexao.getResponseCode();
            System.out.println("Exercício 12d - PUT atualizar item - Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 12d - Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    // Exercício 12e: Remover item com DELETE
    private static void removerItemComDelete() throws IOException {
        HttpURLConnection conexao = null;

        try {
            URL url = new URL(SIMPLEAPI_BASE + "/items/9780123456789");
            conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("DELETE");
            conexao.setRequestProperty("Accept", "application/json");

            int status = conexao.getResponseCode();
            System.out.println("Exercício 12e - DELETE remover item - Status HTTP: " + status);

            InputStream stream;
            if (status >= 200 && status < 300) {
                stream = conexao.getInputStream();
            } else {
                stream = conexao.getErrorStream();
            }

            System.out.println("Exercício 12e - Resposta: " + lerResposta(stream));

        } finally {
            if (conexao != null) {
                conexao.disconnect();
            }
        }
    }

    private static String lerResposta(InputStream stream) throws IOException {
        if (stream == null) {
            return "";
        }

        StringBuilder resposta = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                resposta.append(linha);
            }
        }
        return resposta.toString();
    }
}