package passafomelanches;

import java.util.*;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        // Compatibilidade para ícones no terminal
        try { System.setOut(new PrintStream(System.out, true, "UTF-8")); } catch (Exception e) {}

        Scanner leitor = new Scanner(System.in);
        
        // --- 1. BANCO DE DADOS EM MEMÓRIA ---
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario(1, "gerente", "admin123", "Gerente"));
        usuarios.add(new Usuario(2, "aline", "123", "Atendente"));

        List<Insumo> estoque = new ArrayList<>();
        estoque.add(new Insumo(1, "Pão Brioche", 50, "un"));
        estoque.add(new Insumo(2, "Carne 180g", 40, "un"));

        List<Produto> cardapio = new ArrayList<>();
        cardapio.add(new Produto(1, "X-Bacon Turbo", 28.00, "Lanches"));
        cardapio.add(new Produto(2, "X-Salada Real", 22.00, "Lanches"));

        List<Pedido> filaKDS = new ArrayList<>(); 
        List<Pedido> historicoVendas = new ArrayList<>(); 
        Map<String, Integer> rankingVendas = new HashMap<>();
        Map<String, Double> cupons = new HashMap<>(); // Para a opção 09
        
        double totalFaturado = 0;
        double totalSangria = 0;
        Usuario logado = null;

        // --- 2. LOGIN ---
        while (logado == null) {
            System.out.println("\n  🍔 LOGIN PASSAFOME");
            System.out.print("  👤 USUÁRIO: "); String u = leitor.nextLine();
            System.out.print("  🔑 SENHA:   "); String s = leitor.nextLine();
            for (Usuario user : usuarios) {
                if (user.getLogin().equalsIgnoreCase(u) && user.getSenha().equals(s)) logado = user;
            }
        }

        // --- 3. LOOP DO MENU ---
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n  ──────────────────────────────────────────");
            System.out.println("  ● OPERADOR: " + logado.getLogin().toUpperCase());
            System.out.println("  ──────────────────────────────────────────");
            System.out.println("  [01] 📝 NOVO PEDIDO");
            System.out.println("  [02] 🍳 COZINHA (KDS: " + filaKDS.size() + ")");
            System.out.println("  [03] 📜 HISTÓRICO DE VENDAS");
            System.out.println("  [04] 🏆 RANKING DE PRODUTOS");
            System.out.println("  [05] 💸 REGISTRAR SANGRIA");
            System.out.println("  [06] 📦 ESTOQUE DE INSUMOS");
            System.out.println("  [07] 📊 FECHAMENTO DO DIA");
            
            if (logado.getPerfil().equalsIgnoreCase("Gerente")) {
                System.out.println("  ──────────────────────────────────────────");
                System.out.println("  ⚙️  GESTÃO ADMINISTRATIVA");
                System.out.println("  [08] 🍔 CADASTRAR PRODUTO");
                System.out.println("  [09] 🎟️  CRIAR CUPOM DESCONTO");
                System.out.println("  [10] 👥 GERENCIAR FUNCIONÁRIOS");
                System.out.println("  [11] 🔐 GESTÃO DE PERMISSÕES"); // Adicionada a opção 11
                System.out.println("  [12] 📋 LISTA DE PRODUTOS");
                System.out.println("  [13] 📈 PAINEL DE INTELIGÊNCIA");
            }
            System.out.println("  ──────────────────────────────────────────");
            System.out.println("  [00] 🚪 SAIR DO SISTEMA");
            System.out.print("\n  👉 OPÇÃO: ");

            int op = -1;
            try { op = Integer.parseInt(leitor.nextLine()); } catch (NumberFormatException e) { continue; }

            switch (op) {
                case 1 -> {
                    // NOVO PEDIDO
                    System.out.print("  Cliente: "); String nome = leitor.nextLine();
                    System.out.println("  [1] X-Bacon | [2] X-Salada");
                    int iSel = Integer.parseInt(leitor.nextLine());
                    Produto pSel = (iSel == 1) ? cardapio.get(0) : cardapio.get(1);
                    Pedido p = new Pedido(new Random().nextInt(1000), new Cliente(1, nome, "","",""));
                    p.adicionarItem(pSel);
                    filaKDS.add(p);
                    totalFaturado += pSel.getPreco();
                    rankingVendas.put(pSel.getNome(), rankingVendas.getOrDefault(pSel.getNome(), 0) + 1);
                    System.out.println("  ✅ Pedido enviado!");
                }

                case 2 -> {
                    // COZINHA
                    if(filaKDS.isEmpty()) System.out.println("  Vazia.");
                    else {
                        for(int i=0; i<filaKDS.size(); i++) System.out.println("  ["+i+"] #" + filaKDS.get(i).getId());
                        System.out.print("  Finalizar índice: ");
                        int idx = Integer.parseInt(leitor.nextLine());
                        historicoVendas.add(filaKDS.remove(idx));
                        System.out.println("  ✅ Pronto!");
                    }
                }

                case 3 -> {
                    // HISTÓRICO
                    System.out.println("\n  📜 ÚLTIMAS VENDAS:");
                    historicoVendas.forEach(ped -> System.out.println("  - Pedido #" + ped.getId() + " ("+ped.getCliente().getNome()+")"));
                }

                case 4 -> {
                    // RANKING
                    System.out.println("\n  🏆 RANKING:");
                    rankingVendas.forEach((k, v) -> System.out.println("  - " + k + ": " + v));
                }

                case 5 -> {
                    // SANGRIA
                    System.out.print("  Valor retirada: ");
                    totalSangria += Double.parseDouble(leitor.nextLine());
                    System.out.println("  ✅ Registrado!");
                }

                case 6 -> {
                    // ESTOQUE
                    System.out.println("\n  📦 ESTOQUE:");
                    for(Insumo ins : estoque) System.out.println("  - " + ins.getNome() + ": " + ins.getQuantidadeEstoque());
                }

                case 7 -> {
                    // FECHAMENTO
                    System.out.println("\n  📊 CAIXA:");
                    System.out.println("  Vendas: R$ " + totalFaturado);
                    System.out.println("  Sangrias: R$ " + totalSangria);
                    System.out.println("  Saldo: R$ " + (totalFaturado - totalSangria));
                }

                case 8 -> {
                    // CADASTRAR PRODUTO
                    System.out.print("  Nome Produto: "); String np = leitor.nextLine();
                    System.out.print("  Preço: "); double pp = Double.parseDouble(leitor.nextLine());
                    cardapio.add(new Produto(cardapio.size()+1, np, pp, "Geral"));
                    System.out.println("  ✅ Produto Adicionado!");
                }

                case 9 -> {
                    // CRIAR CUPOM
                    System.out.print("  Nome Cupom: "); String nc = leitor.nextLine().toUpperCase();
                    System.out.print("  % Desconto: "); double dc = Double.parseDouble(leitor.nextLine());
                    cupons.put(nc, dc);
                    System.out.println("  ✅ Cupom ["+nc+"] Criado!");
                }

                case 10 -> {
                    // FUNCIONÁRIOS
                    System.out.println("  1. Listar | 2. Adicionar");
                    if(leitor.nextLine().equals("2")) {
                        System.out.print("  Nome: "); String n = leitor.nextLine();
                        System.out.print("  Perfil: "); String perf = leitor.nextLine();
                        usuarios.add(new Usuario(usuarios.size()+1, n, "123", perf));
                        System.out.println("  ✅ OK!");
                    } else {
                        usuarios.forEach(u -> System.out.println("  - " + u.getLogin()));
                    }
                }
                    
                case 11 -> {
                    // GESTÃO DE PERMISSÕES
                    System.out.println("\n  🔐 GESTÃO DE PERMISSÕES");
                    System.out.println("  ──────────────────────────────────────────");
                    System.out.println("  1. Alterar Perfil de Usuário");
                    System.out.println("  2. Bloquear Acesso");
                    System.out.print("  👉 Escolha: ");
                    String sub11 = leitor.nextLine();
                    
                    if (sub11.equals("1")) {
                        System.out.print("  Login do usuário: ");
                        String loginBusca = leitor.nextLine();
                        for (Usuario u : usuarios) {
                            if (u.getLogin().equalsIgnoreCase(loginBusca)) {
                                System.out.print("  Novo Perfil (Gerente/Atendente): ");
                                u.setPerfil(leitor.nextLine());
                                System.out.println("  ✅ Permissão alterada!");
                            }
                        }
                    } else {
                        System.out.println("  ⚠️ Função em desenvolvimento...");
                    }
                }

                case 12 -> // LISTA PRODUTOS
                    cardapio.forEach(prod -> System.out.println("  - " + prod.getNome() + " (R$ " + prod.getPreco()+")"));

                case 13 -> {
                    // BI
                    double tk = (!historicoVendas.isEmpty()) ? totalFaturado / (historicoVendas.size() + filaKDS.size()) : 0;
                    System.out.println("\n  📈 TICKET MÉDIO: R$ " + tk);
                }

                case 0 -> rodando = false;
                default -> System.out.println("  ⚠️ Opção não implementada.");
            }
            if(rodando) { System.out.println("\n  [Enter]"); leitor.nextLine(); }
        }
    }
}