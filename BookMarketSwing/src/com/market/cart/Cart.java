package com.market.cart;

import java.util.ArrayList;
import com.market.bookitem.Book;

public class Cart implements CartInterface {

    public ArrayList<CartItem> mCartItem = new ArrayList<>();
    public static int mCartCount = 0;

    public Cart() { }

    // 책 목록 출력
    public void printBookList(ArrayList<Book> booklist) {
        for (int i = 0; i < booklist.size(); i++) {
            Book bookitem = booklist.get(i);
            System.out.print(bookitem.getBookId() + " | ");
            System.out.print(bookitem.getName() + " | ");
            System.out.print(bookitem.getUnitPrice() + " | ");
            System.out.print(bookitem.getAuthor() + " | ");
            System.out.print(bookitem.getDescription() + " | ");
            System.out.print(bookitem.getCategory() + " | ");
            System.out.print(bookitem.getReleaseDate());
            System.out.println("");
        }
    }

    // 책 추가
    public void insertBook(Book book) {
        CartItem bookitem = new CartItem(book);
        mCartItem.add(bookitem);
        mCartCount = mCartItem.size();
    }

    // 장바구니 초기화
    public void deleteBook() {
        mCartItem.clear();
        mCartCount = 0;
    }

    // 장바구니 출력
    public void printCart() {
        System.out.println("장바구니 상품 목록:");
        System.out.println("---------------------------------------------");
        System.out.println("        ID \t|     수량 \t|      합계");

        for (int i = 0; i < mCartItem.size(); i++) {
            System.out.print("    " + mCartItem.get(i).getBookID() + " \t| ");
            System.out.print("    " + mCartItem.get(i).getQuantity() + " \t| ");
            System.out.println("    " + mCartItem.get(i).getTotalPrice());
        }

        System.out.println("---------------------------------------------");
    }

    // 장바구니에 이미 있는 책인지 확인
    public boolean isCartInBook(String bookId) {
        boolean flag = false;
        for (int i = 0; i < mCartItem.size(); i++) {
            if (bookId.equals(mCartItem.get(i).getBookID())) {
                mCartItem.get(i).setQuantity(mCartItem.get(i).getQuantity() + 1);
                flag = true;
            }
        }
        return flag;
    }

    // 장바구니 항목 제거
    public void removeCart(int numId) {
        mCartItem.remove(numId);
        mCartCount = mCartItem.size();
    }

    // getter & setter
    public ArrayList<CartItem> getmCartItem() {
        return mCartItem;
    }

    public void setmCartItem(ArrayList<CartItem> mCartItem) {
        this.mCartItem = mCartItem;
        mCartCount = mCartItem.size();
    }
}
