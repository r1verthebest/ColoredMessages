# 🎨 ColoredMessages

![Versão](https://img.shields.io/badge/Versão-1.0.0-blue.svg)
![Linguagem](https://img.shields.io/badge/Linguagem-Java-orange.svg)
![Plataforma](https://img.shields.io/badge/Plataforma-Spigot%201.8.8-green.svg)

O **ColoredMessages** é um plugin de gerenciamento de cores de chat para servidores Minecraft (Bukkit/Spigot). Este projeto foi desenvolvido como um **desafio técnico avaliativo** para a comunidade **ZappyCraft**, focado em demonstrar competência técnica no rank de **Desenvolvedor Esmeralda**.

O foco principal do desenvolvimento foi criar uma ferramenta leve, segura e que seguisse as melhores práticas de gerenciamento de memória e lógica de programação em Java.

---

## 🚀 Funcionalidades

- **Personalização de Chat**: Jogadores podem escolher cores vibrantes para suas mensagens.
- **Sistema de Cooldown Otimizado**: Sistema de espera de 10 segundos para evitar spam de comandos, calculando o tempo real via `System.currentTimeMillis()`.
- **Prevenção de Memory Leaks**: Limpeza ativa de cache para jogadores que removem a cor ou desconectam.
- **Segurança de Permissões**: Verificação granular por cor (`colors.red`, `colors.blue`, etc).
- **Filtro de Formatação**: Bloqueio de códigos como `&k` (obfuscated) ou `&l` (negrito) para manter a estética do chat limpa.

---

## 🛠️ Detalhes Técnicos

O projeto foi estruturado utilizando o padrão **Manager**, separando a lógica de armazenamento da lógica de comando:

* **ColorManager**: Gerencia os estados de cor e o mapa de cooldowns utilizando `HashMap<UUID, Long>`.
* **Comandos**: Implementação robusta de `CommandExecutor` com tratamento de erros (`try-catch`) para garantir que o plugin nunca pare de funcionar por inputs inválidos.
* **Performance**: O sistema de cooldown não utiliza "Schedulers" (tarefas agendadas), o que economiza processamento do servidor, utilizando apenas cálculos matemáticos simples no momento da execução.

---

## 📋 Comandos e Permissões

| Comando | Descrição | Permissão |
| :--- | :--- | :--- |
| `/cor <nome>` | Define sua cor de fala no chat. | `colors.<nome_da_cor>` |
| `/cor remover` | Volta a falar na cor padrão do servidor. | Nenhuma |
| `Bypass` | Ignora o tempo de espera (Cooldown). | `Operador` |

---

## 📥 Como Instalar

1. Certifique-se de que seu servidor utiliza **Java 8** ou superior.
2. Baixe o arquivo `.jar` do plugin.
3. Coloque na pasta `/plugins` do seu servidor Spigot 1.8.x.
4. Reinicie o servidor.

---

## 👨‍💻 Desenvolvedor

Este projeto foi criado por **Francisco Ferreira (r1ver)**.

---
*Este repositório é parte do meu portfólio técnico para a avaliação de Desenvolvedor na ZappyCraft.*
