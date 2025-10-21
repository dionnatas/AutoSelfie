# AutoSelfie 📸

Aplicativo Android de captura de fotos com modo manual e automático (detecção de rosto).

## 🎯 Sobre o Projeto

Este é um projeto Android desenvolvido em Kotlin que permite capturar fotos de duas formas:
- **Modo Manual**: O usuário tira a foto manualmente clicando no botão
- **Modo Automático**: A câmera detecta um rosto e tira a foto automaticamente

## 🛠️ Tecnologias Utilizadas

- **Kotlin** - Linguagem de programação
- **CameraX** - API moderna de câmera do Android
- **ML Kit Face Detection** - Detecção de rostos
- **View Binding** - Vinculação de views
- **Material Design 3** - Interface moderna

## 📋 Pré-requisitos

- Android Studio Arctic Fox ou superior
- SDK Android 24 (Android 7.0) ou superior
- Dispositivo/Emulador com câmera

## 🚀 Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/dionnatas/AutoSelfie.git
```

2. Abra o projeto no Android Studio

3. Aguarde o Gradle sincronizar

4. Execute no dispositivo/emulador

## 📝 Estrutura do Projeto

```
app/src/main/
├── java/com/example/autoselfie/
│   ├── MainActivity.kt              # Tela principal com botões
│   ├── ManualCameraFragment.kt      # Fragment para captura manual
│   ├── AutoCameraFragment.kt        # Fragment para captura automática
│   ├── DisplayPhotoActivity.kt      # Exibe a foto capturada
│   ├── camera/
│   │   └── CameraXHelper.kt         # Helper para CameraX
│   └── ml/
│       └── FaceAnalyzer.kt          # Análise de detecção de rosto
└── res/
    └── layout/
        ├── activity_main.xml
        ├── fragment_camera_manual.xml
        ├── fragment_camera_auto.xml
        └── activity_display_photo.xml
```


