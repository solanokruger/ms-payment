# ms-payment

## Configuração de Chaves RSA

Para executar a aplicação, é necessário criar chaves RSA 2048 para autenticação (Spring OAuth2 aceita apenas 2048 bits).

### Passo 1: Gerar a Chave RSA 2048
1. Acesse: https://cryptotools.net/rsagen
2. Selecione o tamanho de **2048 bits**
3. Clique em "Generate" para gerar a chave pública e privada
4. Copie a **chave privada** (em formato PEM)

### Passo 2: Converter para PKCS#8
1. Acesse: https://decoder.link/rsa_converter
2. Cole a chave privada gerada no passo anterior
3. Certifique-se que está convertendo para **PKCS#8**
4. Clique em "Convert"

### Passo 3: Salvar as Chaves
- Salve a **chave privada convertida** em: `src/main/resources/private_key.pem`
- Salve a **chave pública** em: `src/main/resources/public_key.pem`

## Executar Docker daemon

```bash
sudo dockerd
```
