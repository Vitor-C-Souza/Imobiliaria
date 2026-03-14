# Imobiliária App 🏠

Um aplicativo moderno de imobiliária desenvolvido com **Jetpack Compose**, focado em uma experiência de usuário fluida e design elegante para busca de propriedades.

## 🚀 Funcionalidades

- **Exploração de Propriedades**: Visualize uma lista variada de imóveis (casas, apartamentos, vilas, etc.) com detalhes como preço, localização e características.
- **Sistema de Filtros Inteligente**:
    - Filtre imóveis por categoria (Casa, Apartamento, Vila, Bangalô, Terreno).
    - Lógica de "Toggle": Clique para filtrar, clique novamente para remover o filtro.
    - Normalização de texto: O filtro ignora acentos e diferenças entre maiúsculas/minúsculas (ex: "Bangalô" encontra "bangalo").
- **Design Responsivo**: Lista de categorias horizontal centralizada e adaptável.
- **Perfil do Usuário**: Tela de perfil dedicada com informações de contato.
- **Interface Moderna**: Uso de Material Design 3, ícones personalizados e paleta de cores otimizada para legibilidade.

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: [Kotlin](https://kotlinlang.org/): 2.2.10
- **Android Gradle Plugin (AGP)**: 9.1.0
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose): BOM 2024.09.00
- **Navegação**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation): 2.9.3
- **Carregamento de Imagens**: [Coil](https://coil-kt.github.io/coil/): 2.7.0
- **Arquitetura**: MVVM (Model-View-ViewModel)
- **Componentes**: Material 3

## ⚙️ Guia de Instalação

Para rodar este projeto localmente, siga os passos abaixo:

1. **Clonar o Repositório**:
   ```bash
   git clone https://github.com/seu-usuario/imobiliaria.git
   ```

2. **Abrir no Android Studio**:
   - Abra o Android Studio (Ladybug ou superior recomendado).
   - Vá em `File > Open` e selecione a pasta do projeto.

3. **Sincronizar com o Gradle**:
   - Aguarde o Android Studio finalizar o download das dependências e a sincronização do Gradle.

4. **Executar o App**:
   - Conecte um dispositivo físico ou inicie um emulador (API 24+ recomendado).
   - Clique no botão de "Run" (ícone de play verde) no Android Studio.

## 📂 Estrutura do Projeto

- `core/model`: Definição de dados e modelos de propriedades.
- `core/viewmodel`: Lógica de negócios e gerenciamento de estado da UI.
- `presentation/components`: Componentes reutilizáveis (TopBar, CategoriesRow, PropertyCard, etc.).
- `presentation/home`: Tela principal de listagem e filtros.
- `presentation/profile`: Tela de informações do usuário.

## 📄 Licença

Este projeto está sob a licença **MIT**. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## ✒️ Autor

Desenvolvido por **Vitor Souza**.
