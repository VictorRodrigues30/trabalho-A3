    public class Produto{
        // Atributos privados (Encapsulamento)
            private String produto;
            private int quantidade;
            private double valor;

        // Construtor: serve para criar o produto já com nome e quantidade
        public Produto(String produto, int quantidade, double valor) {
            this.produto = produto;
            if (quantidade >= 0) {
                this.quantidade = quantidade;
            }else{
                this.quantidade = 0;
                System.out.println("Erro: Quantidade não pode ser negativa. Definido como 0.");   
            }
            if (valor > 0) {
                this.valor = valor;
            }else{
                this.valor = 0.0;
                System.out.println("Erro: O valor deve ser maior que 0. Definido como 0.0.");
            }
        }

        public String getProduto() {
            return produto;
        }

        public void setProduto(String produto) {
            this.produto = produto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            if (quantidade >= 0) {
                this.quantidade = quantidade;
            } else {
                System.out.println("Erro: Quantidade não pode ser negativa. Definido como 0.");
            }
        }
        
        public double getValor() {
            return valor;
        }

        public void setValor(double valor) {
            if (valor > 0) {
                this.valor = valor;
            } else {
                System.out.println("Erro: O valor deve ser maior que R$ 0,00.");
            }
        }
        public Double valorTotal() {
            return this.quantidade * this.valor;
        }
    }