package teste;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import driver.Drivers;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CompraTest extends Drivers{
	
	@Given("que estou na pagina inicial")
	public void que_estou_na_pagina_inicial() {
	    ChromeOptions options = new ChromeOptions();
	    options.addArguments("--start-maximized");
	    driver = new ChromeDriver(options);
	    driver.get("https://desafio.ui.e2etreinamentos.com.br/home.html");
	}

	@When("seleciono um ativo da lista")
	public void seleciono_um_ativo_da_lista() {
	    
	}

	@When("insiro um preco e quantidade")
	public void insiro_um_preco_e_quantidade() {
	    
	}

	@When("clico no botao {string}")
	public void clico_no_botao(String string) {
	    
	}

	@Then("o valor total da compra deve reduzir o saldo")
	public void o_valor_total_da_compra_deve_reduzir_o_saldo() {
	    
	}

	@Then("a quantidade atualizada na carteira")
	public void a_quantidade_atualizada_na_carteira() {
	    
	}

	@Then("a quantidade reduzida no livro de ofertas")
	public void a_quantidade_reduzida_no_livro_de_ofertas() {
	   
	}




}
