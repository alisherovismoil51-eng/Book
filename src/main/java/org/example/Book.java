package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    private  Long id;
    private  String name;
    private  String title;
    private  String author;
    private  String price;
    private  String categoryid;
    private  String count;


}
