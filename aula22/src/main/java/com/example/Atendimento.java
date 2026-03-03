package com.example;

import javax.swing.JOptionPane;

public class Atendimento {
    private QueueL<Cliente> filaPrioritaria;
    private QueueL<Cliente> filaNormal;

    public Atendimento() {
        filaPrioritaria = new QueueL<>();
        filaNormal = new QueueL<>();
    }

    public void adicionarCliente(Cliente cliente, boolean prioritario) {
        if (prioritario) {
            filaPrioritaria.enqueue(cliente);
        } else {
            filaNormal.enqueue(cliente);
        }
    }

    public void realizarAtendimento() {
        for (int i = 0; i < 2; i++) {
            if (!filaPrioritaria.isEmpty()) {
                atenderProximoCliente(filaPrioritaria);
            } else if (!filaNormal.isEmpty()) {
                atenderProximoCliente(filaNormal);
            } else {
                JOptionPane.showMessageDialog(null, "Todas as filas estão vazias.");
                break;
            }
        }
        
        if (filaNormal.size() >= 1) {
            atenderProximoCliente(filaNormal);
        } else {
            JOptionPane.showMessageDialog(null, "A fila normal está vazia.");
        }
    }
    
    private void atenderProximoCliente(QueueL<Cliente> fila) {
        Cliente cliente = fila.dequeue();
        JOptionPane.showMessageDialog(null, "Atendendo: " + cliente.getNome());
    }
}
