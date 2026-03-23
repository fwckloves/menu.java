public class Carro {

    private String marca;
    private String placa;
    private String cor;

    public Carro(String marca, String placa, String cor) {

        ValidadorCarro.validarMarca(marca);
        ValidadorCarro.validarPlaca(placa);
        ValidadorCarro.validarCor(cor);

        this.marca = marca;
        this.placa = placa;
        this.cor = cor;
    }

    public void mudarCor(String novaCor) {
        ValidadorCarro.validarCor(novaCor);
        this.cor = novaCor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        ValidadorCarro.validarMarca(marca);
        this.marca = marca;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        ValidadorCarro.validarPlaca(placa);
        this.placa = placa;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        ValidadorCarro.validarCor(cor);
        this.cor = cor;
    }

    
    public String toString() {
        return "marca=" + marca +
               ", placa=" + placa +
               ", cor=" + cor;
    }
}