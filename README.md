# PASSAFOME PRO - Sistema de Gestão de Lanches e KDS

### 📊 Status do Projeto
🚀 Concluído / Em deploy

---

## ☕ Objetivo do Software
O **PASSAFOME PRO** é um sistema desktop de automação comercial projetado para otimizar o fluxo de atendimento, produção interna e controle financeiro de lanchonetes e fast-foods. Ele visa eliminar processos manuais e duplicidade de dados, integrando de forma síncrona o lançamento de pedidos em balcão a uma fila de produção digital (KDS - Kitchen Display System), realizando a persistência definitiva em um banco de dados relacional e garantindo níveis rígidos de acesso.

---

## 🛠️ Tecnologias Aplicadas
* **Linguagem de Programação:** Java (JDK 11)
* **Interface Gráfica (UI):** Java Swing (Tema customizado em Dark Mode via código)
* **Banco de Dados Relacional:** MySQL Server
* **API de Persistência:** JDBC (Java Database Connectivity)
* **Controle de Versão:** Git e plataforma GitHub

---

## 👥 Time de Desenvolvedores
* **Geovane Avilla de Souza** - *Analista de Suporte e Desenvolvedor do Sistema*

---

## 📋 Funcionalidades do Sistema (Requisitos Implementados)
* **R01 - Controle de Acesso Seguro (Login):** Autenticação de operadores baseada em consultas SQL diretas, com separação de privilégios de tela baseadas no perfil do funcionário (Gerente e Atendente).
* **R02 - Painel de Vendas Rápido:** Captação de pedidos vinculando a seleção dinâmica do cardápio (carregado dinamicamente via tabelas do MySQL) ao input nominal do cliente.
* **R03 - Fila de Produção KDS (Cozinha):** Listagem e atualização assíncrona das ordens de serviço pendentes para a equipe de preparação.
* **R04 - Conclusão de Pedidos (Baixa Física):** Encerramento de ordens diretamente pelo painel KDS, disparando comandos transacionais de deleção (`DELETE`) física do ID correspondente no banco.
* **R05 - Auditoria Financeira de Caixa:** Rastreamento do faturamento acumulado exibido de forma proeminente no rodapé da aplicação.
* **R06 - Módulo Administrativo de Equipe:** Tela restrita que realiza o mapeamento e listagem em tempo real de colaboradores e cargos cadastrados no servidor SQL, bloqueando acessos não autorizados.
