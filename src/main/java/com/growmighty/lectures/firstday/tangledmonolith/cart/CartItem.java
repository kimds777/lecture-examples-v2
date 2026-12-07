package com.growmighty.lectures.firstday.tangledmonolith.cart;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cart_items")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CartItem {

    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 99;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Integer quantity;

    private CartItem(Long productId, int quantity){
        validationQuantity(quantity);
        this.productId = productId;
        this.quantity = quantity;
    };
    public static CartItem create(Long productId, int quantity) {
        return new CartItem(productId, quantity);
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    void assignCart(Cart cart) {
        this.cart = cart;
    }

    public void changeQuantity(int quantity) {
        this.quantity = quantity;
    }


    private void validationQuantity(Integer quantity) {
        if (quantity == null) {
            throw new IllegalArgumentException("수량이 비어있을 수 없습니다.");
        }else if(quantity < MIN_QUANTITY){
            throw new IllegalArgumentException("유효하지 않은 수량입니다.");
        }else if(quantity > MAX_QUANTITY){
            throw new IllegalArgumentException("최대 수량을 초과하였습니다.");
        }
    }
}
