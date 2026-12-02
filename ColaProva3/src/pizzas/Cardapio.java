package pizzas;

import java.util.ArrayList;

/*
 * POO BÁSICO — Pizzaria (UML -> Java). Pacote: pizzas. Classes: Pizza (abstract), PizzaSalgada, PizzaDoce, Cardapio.
 *
 * COMO LER O UML:  itálico/{abstract}      -> abstract na classe e no método (método sem corpo)
 *                  seta de herança         -> extends + super(...) NA PRIMEIRA LINHA do construtor da filha
 *                  "- x: int"              -> private int x      |  "+ getX()" -> public
 *                  associação 0..*         -> ArrayList<...> private, INICIALIZADO VAZIO no construtor (senão NullPointerException)
 *                  "sem instanceof"        -> chame o método abstrato da mãe (polimorfismo)
 *
 * PIZZA (abstract): guarda nome e precoBase e valida no construtor (IllegalArgumentException com a mensagem do enunciado).
 *   Não pode ser instanciada (new Pizza(...) = erro de COMPILAÇÃO). Declara calcularPreco() abstract.
 * PIZZASALGADA / PIZZADOCE: chamam super(nome, precoBase) e guardam o adicional (borda / cobertura); implementam
 *   calcularPreco() com @Override: precoBase + adicional. O atributo da mãe é private -> use getPrecoBase().
 * CARDAPIO: tem ArrayList<Pizza>; adicionarPizza(Pizza p) aceita QUALQUER filha; calcularTotal() percorre e soma
 *   p.calcularPreco(): o Java executa a versão da classe REAL do objeto (polimorfismo), sem if/instanceof.
 *
 * ARMADILHAS: super fora da primeira linha; esquecer o 'new ArrayList' no construtor; chamar atributo private da mãe direto;
 *   esquecer o 'throws' quando a exceção do enunciado for checked (aqui IllegalArgumentException não precisa).
 *
 * JUNIT 5 (não testado aqui): botão direito no projeto > Build Path > Add Library > JUnit > JUnit 5. Depois, uma classe de teste:
 *     import static org.junit.jupiter.api.Assertions.assertEquals;   import org.junit.jupiter.api.Test;
 *     class TesteCardapio { @Test void total() { Cardapio c = new Cardapio("Casa");
 *         c.adicionarPizza(new PizzaSalgada("Calabresa", 40, 8)); c.adicionarPizza(new PizzaDoce("Chocolate", 35, 5));
 *         assertEquals(88.0, c.calcularTotal(), 0.001); } }
 *   Para checar exceção: assertThrows(IllegalArgumentException.class, () -> new PizzaDoce("X", -1, 0));
 */
public class Cardapio {
	private String nome;
	private ArrayList<Pizza> pizzas; // associação 0..*: cardápio conhece as pizzas

	public Cardapio(String nome) {
		this.nome = nome;
		this.pizzas = new ArrayList<Pizza>(); // coleção inicialmente VAZIA
	}

	public String getNome() {
		return nome;
	}

	public void adicionarPizza(Pizza p) {
		pizzas.add(p);
	}

	public double calcularTotal() {
		double total = 0;
		for (Pizza p : pizzas) {
			total += p.calcularPreco(); // polimorfismo: sem instanceof
		}
		return total;
	}

	public static void main(String[] args) {
		Cardapio c = new Cardapio("Casa");
		c.adicionarPizza(new PizzaSalgada("Calabresa", 40, 8));
		c.adicionarPizza(new PizzaDoce("Chocolate", 35, 5));
		System.out.println("Total: " + c.calcularTotal()); // 88.0
	}
}
