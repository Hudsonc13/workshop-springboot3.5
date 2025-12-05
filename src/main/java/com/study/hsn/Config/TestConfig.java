package com.study.hsn.Config;


import com.study.hsn.Categoria.Categoria;
import com.study.hsn.Categoria.CategoriaDB;
import com.study.hsn.ItemPedido.ItemPedido;
import com.study.hsn.ItemPedido.ItemPedidoDB;
import com.study.hsn.Pedido.Pedido;
import com.study.hsn.Pedido.PedidoDB;
import com.study.hsn.Produto.Produto;
import com.study.hsn.Produto.ProdutoDB;
import com.study.hsn.Usuario.Usuario;
import com.study.hsn.Usuario.UsuarioDB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {


    @Autowired
    private UsuarioDB userDB;
    @Autowired
    private PedidoDB pedidoDB;
    @Autowired
    private CategoriaDB categoriaDB;
    @Autowired
    private ProdutoDB produtoDB;
    @Autowired
    private ItemPedidoDB itempedidoDB;

    @Override
    public void run(String... args) throws Exception {

        Usuario u1 = new Usuario(null, "Maria Brown", "maria@gmail.com", "988888888", "123456");
        Usuario u2 = new Usuario(null, "Alex Green", "alex@gmail.com", "977777777", "123456");

        userDB.saveAll(Arrays.asList(u1,u2));


        Pedido o1 = new Pedido(null, Instant.parse("2019-06-20T19:53:07Z"), u1);
        Pedido o2 = new Pedido(null, Instant.parse("2019-07-21T03:42:10Z"), u2);
        Pedido o3 = new Pedido(null, Instant.parse("2019-07-22T15:21:22Z"), u1);

        pedidoDB.saveAll(Arrays.asList(o1,o2,o3));


        Categoria cat1 = new Categoria(null, "Electronics");
        Categoria cat2 = new Categoria(null, "Books");
        Categoria cat3 = new Categoria(null, "Computers");

        categoriaDB.saveAll(Arrays.asList(cat1, cat2, cat3));

        Produto p1 = new Produto(null, "The Lord of the Rings", "Lorem ipsum dolor sit amet, consectetur.", 90.5, "");
        Produto p2 = new Produto(null, "Smart TV", "Nulla eu imperdiet purus. Maecenas ante.", 2190.0, "");
        Produto p3 = new Produto(null, "Macbook Pro", "Nam eleifend maximus tortor, at mollis.", 1250.0, "");
        Produto p4 = new Produto(null, "PC Gamer", "Donec aliquet odio ac rhoncus cursus.", 1200.0, "");
        Produto p5 = new Produto(null, "Rails for Dummies", "Cras fringilla convallis sem vel faucibus.", 100.99, "");
        
        produtoDB.saveAll(Arrays.asList(p1,p2,p3,p4,p5));


        ItemPedido oi1 = new ItemPedido(o1, p1, 2, p1.getPrice());
        ItemPedido oi2 = new ItemPedido(o1, p3, 1, p3.getPrice());
        ItemPedido oi3 = new ItemPedido(o2, p3, 2, p3.getPrice());
        ItemPedido oi4 = new ItemPedido(o3, p5, 2, p5.getPrice());


        itempedidoDB.saveAll(Arrays.asList(oi1,oi2,oi3,oi4));


    }
}
