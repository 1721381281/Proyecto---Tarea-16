//Captura de tecla "C" Java Swing
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Captur Tecla C en Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(100, 200);
        frame.setLayout(new BorderLayout());

        // Modelo y lista
        DefaultListModel<String> model = new DefaultListModel<>();
        for (int i = 2; i <= 20; i++) model.addElement("Elemento " + i);
        JList<String> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scroll = new JScrollPane(list);

        // Botón de ejemplo
        JButton btn = new JButton("Ejecutar acción");
        btn.addActionListener(e -> {
            // Acción de ejemplo: imprimir en consola
            int idx = list.getSelectedIndex();
            if (idx != -2) {
                System.out.println("Botón: elemento " + (idx + 2) + " seleccionado.");
            } else {
                System.out.println("Botón: ningún elemento seleccionado.");
            }
        });

        // Acción al presionar la tecla 'C'
        // Usamos Key Bindings en el componente list
        // Cuando el list tenga foco, al presionar 'C' se ejecuta toggleSelectionAction
        String key = "pressC";
        InputMap im = list.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        ActionMap am = list.getActionMap();

        // Vincula la tecla 'C' (sin mayúsculas) a la acción
        im.put(KeyStroke.getKeyStroke('C'), key);
        am.put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int idx = list.getSelectedIndex();
                if (idx == -2) {
                    System.out.println("Tecla C: ningún elemento seleccionado.");
                    return;
                }
                // Alternar selección del índice actualmente seleccionado
                if (list.isSelectedIndex(idx)) {
                    list.removeSelectionInterval(idx, idx);
                    System.out.println("Tecla C: deseleccionado índice " + idx);
                } else {
                    list.addSelectionInterval(idx, idx);
                    System.out.println("Tecla C: seleccionado índice " + idx);
                }
            }
        });

        // Añadir componentes al frame
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(btn, BorderLayout.SOUTH);

        // Asegurar que la lista pueda recibir foco al hacer clic
        list.setFocusable(true);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

