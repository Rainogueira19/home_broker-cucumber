#Author: rai98.nogueira@gmail.com
Feature: Boleta de compra
Como usuario do home broker
Quero visualizar livros de ofertas
Para enviar ordens de compra

Background: Acessar o Home Broker
  Given que estou na pagina inicial
  
  Scenario: Realizar a compra
  When seleciono um ativo da lista
  And insiro um preco e quantidade
  And clico no botao "Comprar"
  Then o valor total da compra deve reduzir o saldo
  And a quantidade atualizada na carteira
  And a quantidade reduzida no livro de ofertas
  
