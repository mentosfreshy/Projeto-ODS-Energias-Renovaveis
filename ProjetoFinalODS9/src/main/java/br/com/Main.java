package br.com;

import br.com.model.*;
import br.com.service.*;
import br.com.vo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static EntityManager em;

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PostgresPU");
        em = emf.createEntityManager();

        ClienteService clienteService = new ClienteService(em);
        TipoEnergiaService tipoEnergiaService = new TipoEnergiaService(em);
        InstalacaoService instalacaoService = new InstalacaoService(em);
        MedicaoService medicaoService = new MedicaoService(em);
        RelatorioEnergiaService relatorioService = new RelatorioEnergiaService(em);

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Tipo de Energia");
            System.out.println("3. Cadastrar Instalação");
            System.out.println("4. Cadastrar Medição");
            System.out.println("5. Alterar Medição");
            System.out.println("6. Excluir Medição");
            System.out.println("7. Consultar Medição por ID");
            System.out.println("8. Listar todas as Medições");
            System.out.println("9. Média de kWh por Instalação");
            System.out.println("10. Média de kWh por Tipo de Energia");
            System.out.println("11. Quantidade total de Instalações");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> cadastrarCliente(clienteService);
                case 2 -> cadastrarTipoEnergia(tipoEnergiaService);
                case 3 -> cadastrarInstalacao(instalacaoService, clienteService, tipoEnergiaService);
                case 4 -> cadastrarMedicao(medicaoService, instalacaoService);
                case 5 -> alterarMedicao(medicaoService, instalacaoService);
                case 6 -> excluirMedicao(medicaoService);
                case 7 -> consultarMedicaoPorId(medicaoService);
                case 8 -> listarMedicoes(medicaoService);
                case 9 -> mediaKwhPorInstalacao(relatorioService);
                case 10 -> mediaKwhPorTipoEnergia(relatorioService);
                case 11 -> quantidadeTotalInstalacoes(relatorioService);
                case 0 -> continuar = false;
                default -> System.out.println("Opção inválida!");
            }
        }

        em.close();
        emf.close();
        System.out.println("Programa encerrado.");
    }

    // ----------- FUNCIONALIDADES --------------

    private static void cadastrarCliente(ClienteService clienteService) {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.println("CPF: ");
        String cpf = scanner.nextLine();
        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        clienteService.inserir(cliente);
        System.out.println("Cliente cadastrado!");
    }

    private static void cadastrarTipoEnergia(TipoEnergiaService tipoEnergiaService) {
        System.out.print("Nome do tipo de energia: ");
        String nome = scanner.nextLine();
        TipoEnergia tipo = new TipoEnergia();
        tipo.setNome(nome);
        tipoEnergiaService.inserir(tipo);
        System.out.println("Tipo de energia cadastrado!");
    }

    private static void cadastrarInstalacao(InstalacaoService instalacaoService, ClienteService clienteService, TipoEnergiaService tipoEnergiaService) {
        System.out.print("Nome da instalação: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Custo (R$): ");
        BigDecimal custo = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Data de cadastro (yyyy-MM-dd): ");
        LocalDate data = LocalDate.parse(scanner.nextLine());

        System.out.print("ID do cliente: ");
        Long clienteId = scanner.nextLong();
        scanner.nextLine();
        Cliente cliente = clienteService.buscarClientePorId(clienteId);

        System.out.print("ID do tipo de energia: ");
        Long tipoId = scanner.nextLong();
        scanner.nextLine();
        TipoEnergia tipo = tipoEnergiaService.buscarTipoEnergiaPorId(tipoId);

        if (cliente != null && tipo != null) {
            Instalacao instalacao = new Instalacao();
            instalacao.setNome(nome);
            instalacao.setDescricao(descricao);
            instalacao.setCusto(custo);
            instalacao.setDatacadastro(data);
            instalacao.setCliente(cliente);
            instalacao.setTipoEnergia(tipo);

            instalacaoService.inserir(instalacao);
            System.out.println("Instalação cadastrada!");
        } else {
            System.out.println("Cliente ou Tipo de Energia não encontrado.");
        }
    }

    private static void cadastrarMedicao(MedicaoService medicaoService, InstalacaoService instalacaoService) {
        System.out.print("ID da instalação: ");
        Long instalacaoId = scanner.nextLong();
        scanner.nextLine();
        Instalacao instalacao = instalacaoService.buscarInstalacaoPorId(instalacaoId);

        if (instalacao != null) {
            System.out.print("Data da medição (yyyy-MM-dd): ");
            LocalDate data = LocalDate.parse(scanner.nextLine());

            System.out.print("Quantidade de kWh: ");
            BigDecimal kwh = scanner.nextBigDecimal();
            scanner.nextLine();

            Medicao medicao = new Medicao();
            medicao.setDataMedicao(data);
            medicao.setQuantidadeKwh(kwh);
            medicao.setInstalacao(instalacao);

            medicaoService.inserir(medicao);
            System.out.println("Medição cadastrada!");
        } else {
            System.out.println("Instalação não encontrada.");
        }
    }

    private static void alterarMedicao(MedicaoService medicaoService, InstalacaoService instalacaoService) {
        System.out.print("ID da medição: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        Medicao medicao = medicaoService.buscarMedicaoPorId(id);

        if (medicao != null) {
            System.out.print("Nova data (yyyy-MM-dd): ");
            LocalDate data = LocalDate.parse(scanner.nextLine());

            System.out.print("Nova quantidade de kWh: ");
            BigDecimal kwh = scanner.nextBigDecimal();
            scanner.nextLine();

            System.out.print("Novo ID da instalação: ");
            Long novaId = scanner.nextLong();
            scanner.nextLine();
            Instalacao novaInstalacao = instalacaoService.buscarInstalacaoPorId(novaId);

            if (novaInstalacao != null) {
                medicao.setDataMedicao(data);
                medicao.setQuantidadeKwh(kwh);
                medicao.setInstalacao(novaInstalacao);
                medicaoService.alterar(medicao);
                System.out.println("Medição alterada!");
            } else {
                System.out.println("Instalação não encontrada.");
            }
        } else {
            System.out.println("Medição não encontrada.");
        }
    }

    private static void excluirMedicao(MedicaoService medicaoService) {
        System.out.print("ID da medição: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        Medicao medicao = medicaoService.buscarMedicaoPorId(id);

        if (medicao != null) {
            medicaoService.excluir(medicao);
            System.out.println("Medição excluída!");
        } else {
            System.out.println("Medição não encontrada.");
        }
    }

    private static void consultarMedicaoPorId(MedicaoService medicaoService) {
        System.out.print("ID da medição: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        Medicao medicao = medicaoService.buscarMedicaoPorId(id);

        if (medicao != null) {
            System.out.println("Medição: " + medicao);
        } else {
            System.out.println("Medição não encontrada.");
        }
    }

    private static void listarMedicoes(MedicaoService medicaoService) {
        List<Medicao> medicoes = medicaoService.buscarTodasMedicoes();
        medicoes.forEach(System.out::println);
    }

    private static void mediaKwhPorInstalacao(RelatorioEnergiaService service) {
        System.out.print("ID da instalação: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        MediaKwhInstalacaoVO vo = service.mediaKwhPorInstalacao(id);
        System.out.println(vo);
    }

    private static void mediaKwhPorTipoEnergia(RelatorioEnergiaService service) {
        List<MediaKwhTipoEnergiaVO> lista = service.mediaKwhPorTipoDeEnergia();
        lista.forEach(System.out::println);
    }

    private static void quantidadeTotalInstalacoes(RelatorioEnergiaService service) {
        QuantidadeInstalacoesVO vo = service.contarTotalDeInstalacoes();
        System.out.println(vo);
    }
}
