    public class Cliente implements Comparable<Cliente> {

        private String nombre;
        private String celular;
        private String ine;


        public Cliente(String nombre, String celular, String ine) {
            this.nombre = nombre;
            this.celular = celular;
            this.ine = ine;
        }


        public String getNombre() {

            return nombre;
        }

        public String getCelular() {
        return celular;
        }

        public String getIne() {

            return ine;
        }


        public void setCelular(String celular) {
            this.celular = celular;
        }

        public void setIne(String ine) {
            this.ine = ine;
        }


        @Override
        public int compareTo(Cliente otro) {
            return this.nombre.compareTo(otro.nombre);
        }

        @Override
        public String toString() {
            return "Cliente{" +
                    "nombre='" + nombre + '\'' +
                    ", celular='" + celular + '\'' +
                    ", ine='" + ine + '\'' +
                    '}';
        }
    }

