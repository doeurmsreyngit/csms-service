package com.example.assessment1.controller;

import com.example.assessment1.entity.CardId;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/card-id")
public class CardIdController {
    public static ArrayList<CardId> cardIdArrayList = new ArrayList<>();

    @RequestMapping("/add-card-id")
    @ResponseBody
    public String addStudent(@RequestBody CardId cardId) {
        cardIdArrayList.add(
                cardId
        );
        return "Add card-id success!";
    }

    @RequestMapping("/update-card-id")
    @ResponseBody
    public String updateStudent(@RequestBody CardId cardId) {
        for(CardId c : cardIdArrayList) {
            if (c.getId()== cardId.getId()) {
                c.setMajor(cardId.getMajor());
                c.setIdentifyId(cardId.getIdentifyId());
            }
        }
        return "Updated card-id success!";
    }

    @RequestMapping("/delete-card-id/{id}")
    @ResponseBody
    public String deleteStudent(@PathVariable Long id) {
        for(CardId s : cardIdArrayList) {
            if (s.getId() == id) {
                cardIdArrayList.remove(s);
            }
        }
        return "Deleted card-id success!";
    }

    @RequestMapping("/find-card-by-id/{id}")
    @ResponseBody
    public CardId findStudentById(@PathVariable Long id) {
        CardId cardId = new CardId();
        for(CardId c : cardIdArrayList) {
            if (c.getId() == id) {
                cardId = c;
            }
        }
        return cardId;
    }

    @RequestMapping("/find-all-card-id")
    @ResponseBody
    public List<CardId> findAllStudent() {
        return cardIdArrayList;
    }
}
