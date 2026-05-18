package dao;

import model.Payment;
import java.util.List;

public interface PaymentDAO {
    void addPayment(Payment payment);
    List<Payment> getAllPayments();
    void updateStatut(int id, String statut);
    void deletePayment(int id);
}
