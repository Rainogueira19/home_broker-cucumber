package teste;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import driver.Drivers;
import elementos.Elementos;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CompraTest extends Drivers{
	
	Elementos el = new Elementos();
	
	
	@Given("que estou na pagina inicial")
	public void que_estou_na_pagina_inicial() {
	    ChromeOptions options = new ChromeOptions();
	    options.addArguments("--start-maximized");
	    driver = new ChromeDriver(options);
	    driver.get("https://desafio.ui.e2etreinamentos.com.br/home.html");
	}

	@When("seleciono um ativo da lista")
	public void seleciono_um_ativo_da_lista() {
	    driver.findElement(el.asset).sendKeys("PETR3");
	}

	@When("insiro um preco e quantidade")
	public void insiro_um_preco_e_quantidade() {
		driver.findElement(el.price).sendKeys("30,00");
		driver.findElement(el.quantity).sendKeys("10");
	}

	@When("clico no botao {string}")
	public void clico_no_botao(String botao) throws InterruptedException {
	    driver.findElement(By.xpath("//button[text()='"+botao+"']")).click();
	    Thread.sleep(1000);
	}

	@Then("o valor total da compra deve reduzir o saldo")
	public void o_valor_total_da_compra_deve_reduzir_o_saldo() {
		String pop1 = driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		
		String pop2 = driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		
		driver.findElement(el.balance).getText();
		System.out.println(driver.findElement(el.balance).getText());
		//Thread.sleep(1000);
		
	}

	@Then("a quantidade atualizada na carteira")
	public void a_quantidade_atualizada_na_carteira() {
	    System.out.println(driver.findElement(el.portfolio).getText());
	}

	@Then("a quantidade reduzida no livro de ofertas")
	public void a_quantidade_reduzida_no_livro_de_ofertas() {
	   System.out.println(driver.findElement(By.xpath("//tbody/tr[1]/td[3]")).getText());
	}




}
