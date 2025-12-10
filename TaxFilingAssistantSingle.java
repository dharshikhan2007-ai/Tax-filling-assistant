
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TaxFilingAssistantSingle {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new HomePage();
            }
        });
    }
}

// --- HomePage ---
class HomePage extends JFrame {
    public HomePage() {
        // Frame settings
        setTitle("Tax Filing Assistant");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Premium gradient background - Gold to Deep Purple
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Premium gradient: Gold to Royal Purple
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(218, 165, 32),      // Gold
                    getWidth(), getHeight(), new Color(75, 0, 130)  // Indigo
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Add subtle overlay pattern
                g2d.setColor(new Color(255, 255, 255, 10));
                for (int i = 0; i < getWidth(); i += 60) {
                    g2d.drawLine(i, 0, i + 30, getHeight());
                }
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));

        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("💎 TAX FILING ASSISTANT");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 54));
        titleLabel.setForeground(new Color(255, 215, 0)); // Gold text
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("✨ Smart • Simple • Secure Tax Filing ✨");
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 20));
        subtitleLabel.setForeground(new Color(255, 248, 220)); // Cornsilk
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(Box.createVerticalStrut(40));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitleLabel);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(3, 1, 0, 20));

        JButton startButton = createPremiumButton("🚀 Start Filing", new Color(184, 134, 11), new Color(245, 158, 11));
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new InputForm();
                dispose();
            }
        });

        JButton reportsButton = createPremiumButton("📊 View Reports", new Color(147, 51, 234), new Color(168, 85, 247));
        reportsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    HomePage.this,
                    "Reports feature coming soon!",
                    "Coming Soon",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        JButton exitButton = createPremiumButton("❌ Exit Application", new Color(239, 68, 68), new Color(220, 38, 38));
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                    HomePage.this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        buttonPanel.add(startButton);
        buttonPanel.add(reportsButton);
        buttonPanel.add(exitButton);

        // Center container
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JPanel buttonContainer = new JPanel();
        buttonContainer.setOpaque(false);
        buttonContainer.setLayout(new BorderLayout());
        buttonContainer.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.add(buttonContainer);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setOpaque(false);
        JLabel footerLabel = new JLabel("© 2024-25 Tax Filing Assistant | Powered by Java ☕");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        footerLabel.setForeground(new Color(255, 215, 0));
        footerPanel.add(footerLabel);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createPremiumButton(String text, Color startColor, Color endColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 24));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(450, 80));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        
        // Custom premium button painting
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Premium gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, startColor,
                    button.getWidth(), button.getHeight(), endColor
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), 25, 25);
                
                // Premium border with gold accent
                g2d.setStroke(new BasicStroke(3f));
                g2d.setColor(new Color(255, 215, 0, 180)); // Semi-transparent gold
                g2d.drawRoundRect(2, 2, button.getWidth()-4, button.getHeight()-4, 25, 25);
                
                // Inner glow effect
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.drawRoundRect(5, 5, button.getWidth()-10, button.getHeight()-10, 20, 20);
                
                g2d.dispose();
                super.paint(g, c);
            }
        });
        
        // Premium hover effects
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setFont(new Font("Segoe UI", Font.BOLD, 26));
                button.repaint();
            }
            public void mouseExited(MouseEvent e) {
                button.setFont(new Font("Segoe UI", Font.BOLD, 24));
                button.repaint();
            }
        });
        
        return button;
    }
}

// --- InputForm ---
class InputForm extends JFrame {
    private JTextField nameField;
    private JTextField panField;
    private JTextField annualIncomeField;
    private JTextField deductionsField;
    private JTextField section80cField;
    private JTextField otherIncomeField;

    public InputForm() {
        setTitle("Tax Filing Assistant - Input Details");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Premium background - Rose Gold to Deep Blue
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Premium gradient: Rose Gold to Midnight Blue
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(231, 111, 81),      // Rose Gold
                    getWidth(), getHeight(), new Color(25, 25, 112)  // Midnight Blue
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Premium Header
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Premium header gradient
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(139, 69, 19),      // Saddle Brown
                    getWidth(), 0, new Color(184, 134, 11)  // Dark Goldenrod
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Premium border
                g2d.setStroke(new BasicStroke(2f));
                g2d.setColor(new Color(255, 215, 0));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 20, 20);
            }
        };
        headerPanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));

        JLabel headerLabel = new JLabel("💼 USER INPUT FORM");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        headerLabel.setForeground(new Color(255, 215, 0));
        headerPanel.add(headerLabel);

        // Premium Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 25, 25));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        nameField = new JTextField(20);
        panField = new JTextField(20);
        annualIncomeField = new JTextField(20);
        deductionsField = new JTextField(20);
        section80cField = new JTextField(20);
        otherIncomeField = new JTextField(20);

        JTextField[] fields = {nameField, panField, annualIncomeField,
                               deductionsField, section80cField, otherIncomeField};
        for (JTextField field : fields) {
            field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 215, 0), 2, true),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
            ));
            field.setBackground(new Color(25, 25, 112));
            field.setForeground(new Color(255, 215, 0));
            field.setCaretColor(new Color(255, 215, 0));
        }

        formPanel.add(createPremiumLabel("👤 Full Name *"));
        formPanel.add(nameField);
        formPanel.add(createPremiumLabel("🆔 PAN Number *"));
        formPanel.add(panField);
        formPanel.add(createPremiumLabel("💰 Annual Income (Rs.) *"));
        formPanel.add(annualIncomeField);
        formPanel.add(createPremiumLabel("📉 Total Deductions (Rs.) *"));
        formPanel.add(deductionsField);
        formPanel.add(createPremiumLabel("🏦 Section 80C Investments (Rs.) *"));
        formPanel.add(section80cField);
        formPanel.add(createPremiumLabel("💎 Other Income (Rs.)"));
        formPanel.add(otherIncomeField);

        // Premium Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 25));

        JButton calculateButton = createPremiumButton("✓ Calculate Tax", new Color(34, 139, 34), new Color(0, 128, 0));
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { calculateTax(); }
        });

        JButton clearButton = createPremiumButton("🔄 Clear Form", new Color(255, 140, 0), new Color(255, 69, 0));
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { clearForm(); }
        });

        JButton backButton = createPremiumButton("← Back to Home", new Color(138, 43, 226), new Color(75, 0, 130));
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { new HomePage(); dispose(); }
        });

        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(backButton);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JLabel createPremiumLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 17));
        label.setForeground(new Color(255, 215, 0));
        return label;
    }

    private JButton createPremiumButton(String text, Color startColor, Color endColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(200, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(false);
        
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, startColor, button.getWidth(), button.getHeight(), endColor);
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), 15, 15);
                
                g2d.setStroke(new BasicStroke(2f));
                g2d.setColor(new Color(255, 215, 0, 150));
                g2d.drawRoundRect(1, 1, button.getWidth()-2, button.getHeight()-2, 15, 15);
                
                g2d.dispose();
                super.paint(g, c);
            }
        });
        
        return button;
    }

    private void calculateTax() {
        try {
            String name = nameField.getText().trim();
            String pan = panField.getText().trim();
            String annualIncomeText = annualIncomeField.getText().trim();
            String deductionsText = deductionsField.getText().trim();
            String section80cText = section80cField.getText().trim();
            String otherIncomeText = otherIncomeField.getText().trim();

            if (name.isEmpty() || pan.isEmpty() || annualIncomeText.isEmpty() ||
                deductionsText.isEmpty() || section80cText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields marked with *", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
                JOptionPane.showMessageDialog(this, "Invalid PAN format. Correct format: ABCDE1234F", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double annualIncome = Double.parseDouble(annualIncomeText);
            double deductions = Double.parseDouble(deductionsText);
            double section80c = Double.parseDouble(section80cText);
            double otherIncome = otherIncomeText.isEmpty() ? 0 : Double.parseDouble(otherIncomeText);

            if (annualIncome < 0 || deductions < 0 || section80c < 0 || otherIncome < 0) {
                JOptionPane.showMessageDialog(this, "Values cannot be negative!", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (section80c > 150000) {
                JOptionPane.showMessageDialog(this, "Section 80C limit is Rs.150000. Adjusting to maximum limit.", "Information", JOptionPane.INFORMATION_MESSAGE);
                section80c = 150000;
                section80cField.setText("150000");
            }

            TaxCalculator calculator = new TaxCalculator(name, pan, annualIncome, deductions, section80c, otherIncome);
            new SummaryPage(calculator);
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for income fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText("");
        panField.setText("");
        annualIncomeField.setText("");
        deductionsField.setText("");
        section80cField.setText("");
        otherIncomeField.setText("");
        nameField.requestFocus();
    }
}

// --- TaxCalculator ---
class TaxCalculator {
    private String name;
    private String pan;
    private double annualIncome;
    private double deductions;
    private double section80c;
    private double otherIncome;

    private double grossIncome;
    private double taxableIncome;
    private double totalTax;
    private double cess;

    public TaxCalculator(String name, String pan, double annualIncome,
                        double deductions, double section80c, double otherIncome) {
        this.name = name;
        this.pan = pan;
        this.annualIncome = annualIncome;
        this.deductions = deductions;
        this.section80c = section80c;
        this.otherIncome = otherIncome;
        calculateTax();
    }

    private void calculateTax() {
        grossIncome = annualIncome + otherIncome;
        taxableIncome = grossIncome - deductions;
        if (taxableIncome < 0) taxableIncome = 0;
        double baseTax = calculateNewRegimeTax(taxableIncome);
        cess = baseTax * 0.04;
        totalTax = baseTax + cess;
    }

    private double calculateNewRegimeTax(double income) {
        double tax = 0;
        if (income <= 300000) return 0;
        if (income > 300000) {
            double slab1 = Math.min(income - 300000, 300000);
            tax += slab1 * 0.05;
        }`
        if (income > 600000) {
            double slab2 = Math.min(income - 600000, 300000);
            tax += slab2 * 0.10;
        }
        if (income > 900000) {
            double slab3 = Math.min(income - 900000, 300000);
            tax += slab3 * 0.15;
        }
        if (income > 1200000) {
            double slab4 = Math.min(income - 1200000, 300000);
            tax += slab4 * 0.20;
        }
        if (income > 1500000) {
            tax += (income - 1500000) * 0.30;
        }
        return tax;
    }

    public String getTaxBreakdown() {
        StringBuilder sb = new StringBuilder();
        sb.append("TAX CALCULATION BREAKDOWN\n");
        sb.append("------------------------------------\n\n");
        double income = taxableIncome;
        if (income <= 300000) {
            sb.append(String.format("Up to Rs.3,00,000:           0%% -> Rs.0\n"));
        } else {
            sb.append(String.format("Up to Rs.3,00,000:           0%% -> Rs.0\n"));
            if (income > 300000) {
                double slab1 = Math.min(income - 300000, 300000);
                sb.append(String.format("Rs.3,00,001 - Rs.6,00,000:     5%% -> Rs.%,.2f\n", slab1 * 0.05));
            }
            if (income > 600000) {
                double slab2 = Math.min(income - 600000, 300000);
                sb.append(String.format("Rs.6,00,001 - Rs.9,00,000:    10%% -> Rs.%,.2f\n", slab2 * 0.10));
            }
            if (income > 900000) {
                double slab3 = Math.min(income - 900000, 300000);
                sb.append(String.format("Rs.9,00,001 - Rs.12,00,000:   15%% -> Rs.%,.2f\n", slab3 * 0.15));
            }
            if (income > 1200000) {
                double slab4 = Math.min(income - 1200000, 300000);
                sb.append(String.format("Rs.12,00,001 - Rs.15,00,000:  20%% -> Rs.%,.2f\n", slab4 * 0.20));
            }
            if (income > 1500000) {
                sb.append(String.format("Above Rs.15,00,000:         30%% -> Rs.%,.2f\n", (income - 1500000) * 0.30));
            }
        }
        sb.append("\n------------------------------------\n");
        sb.append(String.format("Base Tax:                     Rs.%,.2f\n", totalTax - cess));
        sb.append(String.format("Health & Education Cess (4%%): Rs.%,.2f\n", cess));
        sb.append("------------------------------------\n");
        sb.append(String.format("TOTAL TAX PAYABLE:            Rs.%,.2f\n", totalTax));
        return sb.toString();
    }

    // getters
    public String getName() { return name; }
    public String getPan() { return pan; }
    public double getGrossIncome() { return grossIncome; }
    public double getTaxableIncome() { return taxableIncome; }
    public double getTotalTax() { return totalTax; }
    public double getRefundOrDue() { return -totalTax; }
}

// --- SummaryPage ---
class SummaryPage extends JFrame {
    private TaxCalculator calculator;
    public SummaryPage(TaxCalculator calculator) {
        this.calculator = calculator;
        setTitle("Tax Filing Assistant - Tax Summary");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Premium background - Emerald to Royal Blue
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Premium gradient: Emerald to Royal Blue
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(16, 185, 129),      // Emerald
                    getWidth(), getHeight(), new Color(29, 78, 216)  // Royal Blue
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Premium pattern overlay
                g2d.setColor(new Color(255, 255, 255, 8));
                for (int i = 0; i < getWidth(); i += 80) {
                    for (int j = 0; j < getHeight(); j += 80) {
                        g2d.fillOval(i, j, 40, 40);
                    }
                }
            }
        };
        mainPanel.setLayout(new BorderLayout(10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // Premium Header
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(75, 0, 130),       // Indigo
                    getWidth(), 0, new Color(138, 43, 226)  // Blue Violet
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2d.setStroke(new BasicStroke(3f));
                g2d.setColor(new Color(255, 215, 0));
                g2d.drawRoundRect(2, 2, getWidth()-4, getHeight()-4, 25, 25);
            }
        };
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        JLabel headerLabel = new JLabel("📊 TAX CALCULATION SUMMARY");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
        headerLabel.setForeground(new Color(255, 215, 0));
        headerPanel.add(headerLabel);

        // Premium Summary Panel
        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(new BorderLayout(15, 15));
        summaryPanel.setOpaque(false);

        // Premium Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(6, 2, 20, 25));
        detailsPanel.setOpaque(false);
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 215, 0), 3, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ),
            "💳 Personal & Financial Details",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(255, 215, 0)
        ));

        detailsPanel.add(createPremiumLabelBold("👤 Name:"));
        detailsPanel.add(createPremiumLabelNormal(calculator.getName()));
        detailsPanel.add(createPremiumLabelBold("🆔 PAN Number:"));
        detailsPanel.add(createPremiumLabelNormal(calculator.getPan()));
        detailsPanel.add(createPremiumLabelBold("💰 Gross Income:"));
        detailsPanel.add(createPremiumLabelAmount(calculator.getGrossIncome(), new Color(50, 205, 50)));
        detailsPanel.add(createPremiumLabelBold("📊 Taxable Income:"));
        detailsPanel.add(createPremiumLabelAmount(calculator.getTaxableIncome(), new Color(30, 144, 255)));
        detailsPanel.add(createPremiumLabelBold("💸 Tax Payable:"));
        detailsPanel.add(createPremiumLabelAmount(calculator.getTotalTax(), new Color(255, 69, 0)));
        detailsPanel.add(createPremiumLabelBold("⚡ Amount Due:"));
        detailsPanel.add(createPremiumLabelAmount(Math.abs(calculator.getRefundOrDue()), new Color(255, 140, 0)));

        // Premium Breakdown Panel
        JPanel breakdownPanel = new JPanel();
        breakdownPanel.setLayout(new BorderLayout());
        breakdownPanel.setOpaque(false);
        breakdownPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 215, 0), 3, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ),
            "📈 Detailed Tax Breakdown",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(255, 215, 0)
        ));

        JTextArea breakdownArea = new JTextArea(calculator.getTaxBreakdown());
        breakdownArea.setFont(new Font("Consolas", Font.BOLD, 15));
        breakdownArea.setEditable(false);
        breakdownArea.setBackground(new Color(25, 25, 112));
        breakdownArea.setForeground(new Color(255, 215, 0));
        breakdownArea.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        breakdownArea.setLineWrap(false);
        breakdownPanel.add(breakdownArea, BorderLayout.CENTER);

        summaryPanel.add(detailsPanel, BorderLayout.NORTH);
        summaryPanel.add(breakdownPanel, BorderLayout.CENTER);

        // Premium Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 25));
        buttonPanel.setOpaque(false);

        JButton saveButton = createPremiumButton("💾 Save Report", new Color(34, 139, 34), new Color(0, 128, 0));
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { saveReport(); }
        });
        
        JButton backButton = createPremiumButton("🏠 Back to Home", new Color(138, 43, 226), new Color(75, 0, 130));
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { new HomePage(); dispose(); }
        });
        
        JButton logoutButton = createPremiumButton("🚪 Logout", new Color(220, 20, 60), new Color(178, 34, 34));
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                // Return to login system
                try {
                    new TaxLoginSystem().setVisible(true);
                } catch (Exception ex) {
                    System.exit(0);
                }
            }
        });
        
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(summaryPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JLabel createPremiumLabelBold(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 17));
        label.setForeground(new Color(255, 215, 0));
        return label;
    }

    private JLabel createPremiumLabelNormal(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(new Color(255, 248, 220));
        return label;
    }

    private JLabel createPremiumLabelAmount(double amount, Color color) {
        JLabel label = new JLabel(String.format("Rs. %,.2f", amount));
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(color);
        return label;
    }

    private JButton createPremiumButton(String text, Color startColor, Color endColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 17));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(220, 55));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(false);
        
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, startColor, button.getWidth(), button.getHeight(), endColor);
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), 20, 20);
                
                g2d.setStroke(new BasicStroke(2f));
                g2d.setColor(new Color(255, 215, 0, 180));
                g2d.drawRoundRect(2, 2, button.getWidth()-4, button.getHeight()-4, 20, 20);
                
                g2d.dispose();
                super.paint(g, c);
            }
        });
        
        return button;
    }

    private void saveReport() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String timestamp = sdf.format(new Date());
            String filename = "TaxReport_" + calculator.getPan() + "_" + timestamp + ".txt";
            FileWriter writer = new FileWriter(filename);
            writer.write("===========================================================\n");
            writer.write("              TAX FILING ASSISTANT - REPORT\n");
            writer.write("===========================================================\n\n");
            writer.write("Report Generated: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()) + "\n\n");
            writer.write("PERSONAL DETAILS\n");
            writer.write("-----------------------------------------------------------\n");
            writer.write("Name:           " + calculator.getName() + "\n");
            writer.write("PAN Number:     " + calculator.getPan() + "\n\n");
            writer.write("FINANCIAL SUMMARY\n");
            writer.write("-----------------------------------------------------------\n");
            writer.write(String.format("Gross Income:       Rs.%,.2f\n", calculator.getGrossIncome()));
            writer.write(String.format("Taxable Income:     Rs.%,.2f\n", calculator.getTaxableIncome()));
            writer.write(String.format("Total Tax Payable:  Rs.%,.2f\n", calculator.getTotalTax()));
            writer.write(String.format("Amount Due:         Rs.%,.2f\n\n", Math.abs(calculator.getRefundOrDue())));
            writer.write(calculator.getTaxBreakdown());
            writer.write("\n\n===========================================================\n");
            writer.write("              END OF REPORT\n");
            writer.write("===========================================================\n");
            writer.close();
            JOptionPane.showMessageDialog(this, "Report saved successfully!\n\nFile: " + filename, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving report: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}