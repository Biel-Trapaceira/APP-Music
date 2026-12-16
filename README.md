# App de Música

**Aluno:** Gabriel Souza Costa  
**Turma:** G101662  
**Tema:** App de Música

## Demonstração

https://github.com/user-attachments/assets/0b7ebce2-204e-48f6-b726-eb6c8ce5b973

## Requisitos funcionais

- **RF01** – O app deve exibir, na tela inicial, a lista de músicas cadastradas, ordenada por artista e, em seguida, por título.
- **RF02** – O app deve exibir a mensagem "Nenhuma música cadastrada" na tela inicial quando não houver músicas salvas.
- **RF03** – O app deve permitir cadastrar uma música informando título, artista, álbum e ano.
- **RF04** – O app deve validar os dados antes de salvar (título e artista obrigatórios, ano numérico entre 1900 e o ano atual) e exibir uma mensagem clara em caso de erro, sem fechar.
- **RF05** – O app deve gravar as músicas em um banco SQLite local e mantê-las depois que for fechado por completo e aberto novamente.
- **RF06** – O app deve permitir editar uma música já cadastrada, abrindo o formulário preenchido ao tocar nela.
- **RF07** – O app deve permitir excluir uma música, pedindo confirmação antes de apagar.
- **RF08** – O app deve atualizar a lista ao voltar das outras telas e mantê-la ao girar a tela.

## Matriz de rastreabilidade

 Requisito  Implementação  Teste 

 RF01  `MainActivity`, `MusicaAdapter`, `MusicaDAO.listar`  Cadastrar músicas fora de ordem e conferir a lista 
 
 RF02  `MainActivity.recarregarLista`, `txtVazio`  Abrir o app sem músicas e ver a mensagem 
 
 RF03  `CadastroActivity`, `MusicaDAO.adicionar`  Preencher o formulário e salvar 
 
 RF04  `Validador`, `ValidacaoException`  Salvar com campos vazios e ano inválido 
 
 RF05  `BancoHelper`, `MusicaDAO`  Fechar o app e abrir de novo 
 
 RF06  `MusicaAdapter`, `CadastroActivity`, `MusicaDAO.atualizar`  Tocar em uma música, editar e salvar 
 
 RF07  `MusicaAdapter`, `MainActivity.confirmarExclusao`, `MusicaDAO.excluir`  Excluir confirmando e cancelando 
 
 RF08  `MainActivity.onResume`  Voltar do cadastro e girar a tela 

 ## Defeito

 Tive a proeza de ter um erro no projeto mas por estar usando a IA de apoio para fazer, sem querer corrigir sem o Debug APP, mas o erro consistia em dar erro ao salvar no banco, apresentando mensagem "Erro ao salvar no banco", e a musica não era salva e podia ate mesmo fechar o APP. 
 
 
 

