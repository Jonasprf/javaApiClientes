package br.com.contiinformatica.repositories;

import br.com.contiinformatica.entities.Cliente;
import br.com.contiinformatica.factories.ConnectionFactory;

public class ClienteRepository {
	
	public void create(Cliente cliente) {
		
		try {
			
			//abrindo a conexão com o banco de dados
			var connectionFactory = new ConnectionFactory();
			var connection = connectionFactory.getConnection();
			
			var statement = connection.prepareStatement("INSERT INTO cliente(id, nome , email,telefone) VALUES(?,?,?,?)");
			statement.setString(1, cliente.getId().toString());
			statement.setString(2, cliente.getNome());
			statement.setString(3, cliente.getEmail());
			statement.setString(4, cliente.getTelefone());
			statement.execute();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	
}
