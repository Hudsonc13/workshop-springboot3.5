package com.study.hsn.Pedido;

public enum PedidoStatus {

    AGUARDANDO_PAGAMENTO(0),
    PAGO(1),
    ENVIADO(2),
    ENTREGUE(3),
    CANCELADO(4);

    private Integer value = 0;

    private PedidoStatus(Integer value){
        this.value = value;
    }

    public Integer getCode(){
        return value;
    }

    public static PedidoStatus ValueOf(Integer code){
        for(PedidoStatus v : PedidoStatus.values()){
            if(v.getCode() == code){
                return v;
            }
        }
        throw new IllegalArgumentException("Código Invalido");
    }


}
