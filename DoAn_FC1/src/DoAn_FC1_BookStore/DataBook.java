package DoAn_FC1_BookStore;

import javax.swing.table.DefaultTableModel;

public class DataBook {

    public static DefaultTableModel booksAvailable = new DefaultTableModel(
            new Object[][]{
                {"Đắc nhân tâm", 50000},
                {"DragonBall", 35000},
                {"Sự im lặng của bầy cừu", 50000},
                {"Thiên tài bên trái, kẻ điên bên phải", 50000},
                {"Đi tìm lối sống", 50000},
                {"Đàn ông sao hoả, đàn bà sao kim", 50000},
                {"Nhà giả Kim", 50000},
                {"Tâm lý học tội phạm", 50000},
                {"Doraemon", 35000},
                {"Trí tuệ Do Thái", 50000}
            },
            new String[]{"BOOK_NAME", "PRICE"}
    );

    public static DefaultTableModel orders = new DefaultTableModel(
            new Object[][]{},
            new String[]{"NAME", "ADDRESS", "BOOK_NAME", "PRICE", "DELIVERY_DATE"}
    );
}
