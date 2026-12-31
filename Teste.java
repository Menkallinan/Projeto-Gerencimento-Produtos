import java.sql.Connection;
import java.util.List;

public class Teste{

	private static void mostrarProdutos(ProdutoDAO produtoDAO){

		List<Produto> todosProdutos = produtoDAO.listarTodos();
		if(todosProdutos.isEmpty())
			System.out.println("Não há produtos");
		else{
			for(Produto p : todosProdutos){
				System.out.println(p.getId() +" : " + p.getNome());
			}
		}
	}

	public static void main(String[] args){

		try(Connection conexao = ConexaoDB.conectar()){

			ProdutoDAO produtoDAO = new ProdutoDAO(conexao);



			Produto novoProduto1 = new Produto("Notebook", 10, 1999.99, "Em estoque");
			Produto novoProduto2 = new Produto("Calça", 2, 200, "Baixo estoque");


			produtoDAO.inserir(novoProduto1);
			produtoDAO.inserir(novoProduto2);
			mostrarProdutos(produtoDAO);

			//produtoDAO.excluir(0);
			//mostrarProdutos(produtoDAO);

			produtoDAO.excluirTodos();
			mostrarProdutos(produtoDAO);



		}catch(Exception e){

			System.err.println("Erro geral:" + e.getMessage());
		}


	}
	
}