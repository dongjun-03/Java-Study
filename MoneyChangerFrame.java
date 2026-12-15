import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.event.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        // 프레임 title에 본인 이름과 학번 표시
        setTitle("Money Changer (미니 POS & 더치페이) - 조동준 22011947");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(780, 600);
        setResizable(false);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        // 환산할 돈의 종류와 이름
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
        private String[] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"};
        private JTextField source;                   // 결제 금액 
        private JTextField[] tf = new JTextField[8]; // 환산된 돈의 개수 출력칸

        // POS 거스름돈 입력 (비워두면 금액 분할, 입력하면 거스름돈 계산)
        private JTextField paidField;
        private JLabel[] subLabels = new JLabel[8];
        private JLabel resultInfoLabel;
        private JLabel totalCountLabel;

        // 카페 메뉴 다중 수량 주문 (- / + 버튼)
        private String[] menuNames = {
            "아메리카노", "카페라떼", "치즈케이크",
            "크로플", "딸기라떼", "망고스무디"
        };
        private int[] menuPrices = {4500, 5000, 6500, 5500, 5800, 6200};
        private int[] menuCounts = new int[menuNames.length];
        private JButton[] minusBtns = new JButton[menuNames.length];
        private JButton[] plusBtns = new JButton[menuNames.length];
        private JLabel[] countLabels = new JLabel[menuNames.length];
        private JLabel[] menuSubLabels = new JLabel[menuNames.length];
        private JLabel menuTotalLabel;

        // 더치페이 인원수 슬라이더 
        private JSlider dutchSlider;
        private JLabel peopleValueLabel;
        private JLabel dutchInfoLabel;

        // 결제 및 정산 내역 리스트 
        private DefaultListModel<String> historyModel = new DefaultListModel<>();
        private JList<String> historyList;

        private NumberFormat nf = NumberFormat.getInstance();
        private DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm:ss");

        public MyPanel() {
            setBackground(new Color(245, 247, 250)); // 패널 배경색
            setLayout(null);                          // 배치관리자 제거

            Font headerFont = new Font("맑은 고딕", Font.BOLD, 15);
            Font titleFont = new Font("맑은 고딕", Font.BOLD, 13);
            Font normalFont = new Font("맑은 고딕", Font.PLAIN, 12);
            Font boldFont = new Font("맑은 고딕", Font.BOLD, 12);

            // ================== 상단 헤더 ==================
            JLabel headerLabel = new JLabel("미니 POS 거스름돈 & 더치페이 동전 교환기");
            headerLabel.setFont(headerFont);
            headerLabel.setForeground(new Color(15, 23, 42));
            headerLabel.setBounds(20, 14, 380, 26);
            add(headerLabel);

            JButton resetAllBtn = new JButton("전체 초기화");
            resetAllBtn.setFont(boldFont);
            resetAllBtn.setBounds(640, 13, 110, 28);
            add(resetAllBtn);

            // ================== 좌측 카드: 기본 동전 교환기 + POS 결제 ==================
            JLabel leftTitle = new JLabel("화폐 분할 및 거스름돈 계산");
            leftTitle.setFont(titleFont);
            leftTitle.setForeground(new Color(30, 64, 175));
            leftTitle.setBounds(26, 60, 260, 22);
            add(leftTitle);

            // 결제 금액 
            JLabel la = new JLabel("결제 금액");
            la.setFont(boldFont);
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(62, 26);
            la.setLocation(20, 90);
            add(la);

            source = new JTextField(30);
            source.setFont(normalFont);
            source.setSize(160, 26);
            source.setLocation(90, 90);
            add(source);

            JButton calcBtn = new JButton("계산");
            calcBtn.setFont(boldFont);
            calcBtn.setBackground(new Color(37, 99, 235));
            calcBtn.setForeground(Color.WHITE);
            calcBtn.setSize(95, 26);
            calcBtn.setLocation(258, 90);
            add(calcBtn);

            // 받은 금액 (비워두면 일반 분할, 입력하면 자동으로 거스름돈 계산)
            JLabel paidLabel = new JLabel("받은 금액");
            paidLabel.setFont(boldFont);
            paidLabel.setHorizontalAlignment(JLabel.RIGHT);
            paidLabel.setBounds(20, 124, 62, 26);
            add(paidLabel);

            paidField = new JTextField(30);
            paidField.setFont(normalFont);
            paidField.setBounds(90, 124, 160, 26);
            paidField.setToolTipText("비워두면 금액 분할, 입력하면 거스름돈을 계산합니다.");
            add(paidField);

            JButton clearPaidBtn = new JButton("비우기");
            clearPaidBtn.setFont(normalFont);
            clearPaidBtn.setBounds(258, 124, 95, 26);
            add(clearPaidBtn);

            // 받은 금액 빠른 입력 버튼
            JLabel quickLabel = new JLabel("현금 추가");
            quickLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
            quickLabel.setForeground(Color.GRAY);
            quickLabel.setHorizontalAlignment(JLabel.RIGHT);
            quickLabel.setBounds(20, 158, 62, 24);
            add(quickLabel);

            int[] quickAmounts = {1000, 5000, 10000, 50000};
            String[] quickTexts = {"+1천", "+5천", "+1만", "+5만"};
            for (int i = 0; i < quickAmounts.length; i++) {
                JButton qBtn = new JButton(quickTexts[i]);
                qBtn.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
                qBtn.setMargin(new Insets(0, 0, 0, 0));
                qBtn.setBounds(90 + i * 66, 158, 62, 24);
                int addVal = quickAmounts[i];
                qBtn.addActionListener(e -> addQuickPaid(addVal));
                add(qBtn);
            }

            resultInfoLabel = new JLabel("금액 입력 후 계산 (받은 금액 입력 시 거스름돈 자동 계산)");
            resultInfoLabel.setFont(new Font("맑은 고딕", Font.BOLD, 11));
            resultInfoLabel.setForeground(new Color(180, 83, 9));
            resultInfoLabel.setBounds(24, 194, 335, 22);
            add(resultInfoLabel);

            //  계산된 액수별 돈의 개수 출력 필드 8개
            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setFont(boldFont);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(55, 26);
                la.setLocation(26, 224 + i * 34);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setFont(normalFont);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setEditable(false);
                tf[i].setBackground(Color.WHITE);
                tf[i].setSize(85, 26);
                tf[i].setLocation(90, 224 + i * 34);
                add(tf[i]);

                String unitWord = (unit[i] >= 1000) ? "장" : "개";
                subLabels[i] = new JLabel(unitWord + "  (0원)");
                subLabels[i].setFont(normalFont);
                subLabels[i].setForeground(Color.DARK_GRAY);
                subLabels[i].setBounds(185, 224 + i * 34, 165, 26);
                add(subLabels[i]);
            }

            totalCountLabel = new JLabel("총 화폐 수량: 지폐 0장, 동전 0개 (합계 0개)");
            totalCountLabel.setFont(boldFont);
            totalCountLabel.setForeground(new Color(30, 41, 59));
            totalCountLabel.setBounds(26, 512, 330, 24);
            add(totalCountLabel);

            // ================== 우측 상단 카드: 카페 메뉴 다중 수량 주문 ==================
            JLabel menuTitle = new JLabel("1. 카페 메뉴 주문 (수량 선택)");
            menuTitle.setFont(titleFont);
            menuTitle.setForeground(new Color(21, 128, 61));
            menuTitle.setBounds(390, 58, 240, 22);
            add(menuTitle);

            JButton clearMenuBtn = new JButton("메뉴 비우기");
            clearMenuBtn.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
            clearMenuBtn.setMargin(new Insets(0, 0, 0, 0));
            clearMenuBtn.setBounds(650, 56, 88, 24);
            clearMenuBtn.addActionListener(e -> clearMenu());
            add(clearMenuBtn);

            for (int i = 0; i < menuNames.length; i++) {
                final int idx = i;
                int rowY = 86 + i * 26;

                JLabel nameLabel = new JLabel(menuNames[i] + " (" + nf.format(menuPrices[i]) + "원)");
                nameLabel.setFont(normalFont);
                nameLabel.setBounds(392, rowY, 146, 22);
                add(nameLabel);

                minusBtns[i] = new JButton("-");
                minusBtns[i].setFont(boldFont);
                minusBtns[i].setMargin(new Insets(0, 0, 0, 0));
                minusBtns[i].setBounds(542, rowY, 26, 22);
                minusBtns[i].setEnabled(false);
                minusBtns[i].addActionListener(e -> changeMenuCount(idx, -1));
                add(minusBtns[i]);

                countLabels[i] = new JLabel("0", SwingConstants.CENTER);
                countLabels[i].setFont(normalFont);
                countLabels[i].setForeground(Color.GRAY);
                countLabels[i].setBounds(570, rowY, 34, 22);
                add(countLabels[i]);

                plusBtns[i] = new JButton("+");
                plusBtns[i].setFont(boldFont);
                plusBtns[i].setMargin(new Insets(0, 0, 0, 0));
                plusBtns[i].setBounds(606, rowY, 26, 22);
                plusBtns[i].addActionListener(e -> changeMenuCount(idx, 1));
                add(plusBtns[i]);

                menuSubLabels[i] = new JLabel("0원", SwingConstants.RIGHT);
                menuSubLabels[i].setFont(normalFont);
                menuSubLabels[i].setForeground(Color.GRAY);
                menuSubLabels[i].setBounds(636, rowY, 102, 22);
                add(menuSubLabels[i]);
            }

            menuTotalLabel = new JLabel("주문 합계: 총 0개  |  0원");
            menuTotalLabel.setFont(boldFont);
            menuTotalLabel.setForeground(new Color(21, 128, 61));
            menuTotalLabel.setBounds(392, 244, 346, 22);
            add(menuTotalLabel);

            // ================== 우측 중단 카드: 더치페이  ==================
            JLabel dutchTitle = new JLabel("2. 더치페이 인원수 (1~8명)");
            dutchTitle.setFont(titleFont);
            dutchTitle.setForeground(new Color(126, 34, 206));
            dutchTitle.setBounds(390, 288, 230, 22);
            add(dutchTitle);

            peopleValueLabel = new JLabel("현재: 1명");
            peopleValueLabel.setFont(titleFont);
            peopleValueLabel.setForeground(new Color(126, 34, 206));
            peopleValueLabel.setHorizontalAlignment(JLabel.RIGHT);
            peopleValueLabel.setBounds(630, 288, 108, 22);
            add(peopleValueLabel);

            dutchSlider = new JSlider(1, 8, 1);
            dutchSlider.setOpaque(false);
            dutchSlider.setMajorTickSpacing(1);
            dutchSlider.setPaintTicks(true);
            dutchSlider.setPaintLabels(true);
            dutchSlider.setSnapToTicks(true);
            dutchSlider.setBounds(390, 312, 348, 44);
            add(dutchSlider);

            dutchInfoLabel = new JLabel("1인당 결제 금액: 0원");
            dutchInfoLabel.setFont(boldFont);
            dutchInfoLabel.setForeground(Color.DARK_GRAY);
            dutchInfoLabel.setBounds(394, 360, 345, 22);
            add(dutchInfoLabel);

            // ================== 우측 하단 카드: 정산 내역  ==================
            JLabel historyTitle = new JLabel("3. 결제 및 거스름돈 정산 내역");
            historyTitle.setFont(titleFont);
            historyTitle.setForeground(new Color(30, 41, 59));
            historyTitle.setBounds(390, 404, 220, 22);
            add(historyTitle);

            JButton delHistoryBtn = new JButton("선택 삭제");
            delHistoryBtn.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
            delHistoryBtn.setMargin(new Insets(0, 0, 0, 0));
            delHistoryBtn.setBounds(650, 402, 88, 24);
            add(delHistoryBtn);

            historyList = new JList<>(historyModel);
            historyList.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
            JScrollPane scrollPane = new JScrollPane(historyList);
            scrollPane.setBounds(390, 432, 348, 108);
            add(scrollPane);

            // ================== 이벤트 리스너 연결 ==================
            ActionListener calcAction = e -> calculate(true);
            calcBtn.addActionListener(calcAction);
            source.addActionListener(calcAction);
            paidField.addActionListener(calcAction);

            clearPaidBtn.addActionListener(e -> {
                paidField.setText("");
                if (!source.getText().trim().isEmpty()) {
                    calculate(false);
                }
            });

            dutchSlider.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    peopleValueLabel.setText("현재: " + dutchSlider.getValue() + "명");
                    if (!source.getText().trim().isEmpty()) {
                        calculate(false);
                    }
                }
            });

            delHistoryBtn.addActionListener(e -> {
                int idx = historyList.getSelectedIndex();
                if (idx != -1) {
                    historyModel.remove(idx);
                } else {
                    JOptionPane.showMessageDialog(MyPanel.this, "삭제할 내역을 리스트에서 선택해 주세요.");
                }
            });

            resetAllBtn.addActionListener(e -> resetAll());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            drawCard(g2, 14, 50, 352, 500);   // 좌측 동전교환기 카드
            drawCard(g2, 378, 50, 372, 222);  // 우측 상단 메뉴 주문 카드
            drawCard(g2, 378, 280, 372, 108); // 우측 중단 더치페이 카드
            drawCard(g2, 378, 396, 372, 154); // 우측 하단 정산내역 카드
        }

        private void drawCard(Graphics2D g2, int x, int y, int w, int h) {
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(x, y, w, h, 14, 14);
            g2.setColor(new Color(203, 213, 225));
            g2.drawRoundRect(x, y, w, h, 14, 14);
        }

        // 메뉴 수량 증감 처리 
        private void changeMenuCount(int idx, int delta) {
            int next = Math.max(0, Math.min(99, menuCounts[idx] + delta));
            menuCounts[idx] = next;
            minusBtns[idx].setEnabled(next > 0);

            countLabels[idx].setText(Integer.toString(next));
            if (next > 0) {
                countLabels[idx].setFont(new Font("맑은 고딕", Font.BOLD, 12));
                countLabels[idx].setForeground(new Color(37, 99, 235));
                menuSubLabels[idx].setForeground(new Color(15, 23, 42));
            } else {
                countLabels[idx].setFont(new Font("맑은 고딕", Font.PLAIN, 12));
                countLabels[idx].setForeground(Color.GRAY);
                menuSubLabels[idx].setForeground(Color.GRAY);
            }
            menuSubLabels[idx].setText(nf.format((long) next * menuPrices[idx]) + "원");

            updateMenuTotal();
        }

        private void updateMenuTotal() {
            int totalQty = 0;
            int sum = 0;
            for (int i = 0; i < menuNames.length; i++) {
                totalQty += menuCounts[i];
                sum += menuCounts[i] * menuPrices[i];
            }
            menuTotalLabel.setText("주문 합계: 총 " + totalQty + "개  |  " + nf.format(sum) + "원");
            source.setText(sum > 0 ? Integer.toString(sum) : "");

            if (sum > 0) {
                calculate(false);
            } else {
                clearResultFields();
                dutchInfoLabel.setText("1인당 결제 금액: 0원");
                resultInfoLabel.setForeground(new Color(180, 83, 9));
                resultInfoLabel.setText("금액 입력 후 계산 (받은 금액 입력 시 거스름돈 자동 계산)");
            }
        }

        private void clearMenu() {
            for (int i = 0; i < menuNames.length; i++) {
                menuCounts[i] = 0;
                minusBtns[i].setEnabled(false);
                countLabels[i].setText("0");
                countLabels[i].setFont(new Font("맑은 고딕", Font.PLAIN, 12));
                countLabels[i].setForeground(Color.GRAY);
                menuSubLabels[i].setText("0원");
                menuSubLabels[i].setForeground(Color.GRAY);
            }
            updateMenuTotal();
        }

        // 주문 내역 요약 문자열 생성 
        private String getOrderSummary(int baseMoney) {
            int menuSum = 0;
            String firstItem = null;
            int kindCount = 0;
            for (int i = 0; i < menuNames.length; i++) {
                if (menuCounts[i] > 0) {
                    menuSum += menuCounts[i] * menuPrices[i];
                    if (firstItem == null) {
                        firstItem = menuNames[i] + "x" + menuCounts[i];
                    }
                    kindCount++;
                }
            }
            if (kindCount == 0 || menuSum != baseMoney) return "";
            return (kindCount == 1) ? " (" + firstItem + ")" : " (" + firstItem + " 외 " + (kindCount - 1) + "종)";
        }

        private void addQuickPaid(int amount) {
            int current = 0;
            try {
                String raw = paidField.getText().replace(",", "").trim();
                if (!raw.isEmpty()) current = Integer.parseInt(raw);
            } catch (NumberFormatException ignored) {
            }
            paidField.setText(Integer.toString(current + amount));
            if (!source.getText().trim().isEmpty()) {
                calculate(false);
            }
        }

        // 받은 금액이 비어있으면 금액 분할, 입력되어 있으면 거스름돈 분할
        private void calculate(boolean saveHistory) {
            String str = source.getText().replace(",", "").trim();
            if (str.length() == 0) {
                if (saveHistory) {
                    JOptionPane.showMessageDialog(this, "결제 금액을 입력하거나 메뉴를 주문해 주세요.");
                }
                return;
            }

            int baseMoney;
            try {
                baseMoney = Integer.parseInt(str);
                if (baseMoney < 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                if (saveHistory) {
                    JOptionPane.showMessageDialog(this, "0 이상의 올바른 숫자만 입력해 주세요.");
                }
                return;
            }

            int people = dutchSlider.getValue();
            int payPerPerson = baseMoney / people;
            int remainder = baseMoney % people;

            if (people == 1) {
                dutchInfoLabel.setText("1인당 결제 금액: " + nf.format(payPerPerson) + "원");
            } else {
                dutchInfoLabel.setText("1인당 " + nf.format(payPerPerson) + "원 (나머지 " + nf.format(remainder) + "원)");
            }

            String paidStr = paidField.getText().replace(",", "").trim();
            String orderTag = getOrderSummary(baseMoney);
            int targetMoney;
            String logEntry;
            String now = LocalTime.now().format(timeFmt);

            if (!paidStr.isEmpty()) {
                int paidMoney;
                try {
                    paidMoney = Integer.parseInt(paidStr);
                    if (paidMoney < 0) throw new NumberFormatException();
                } catch (NumberFormatException ex) {
                    if (saveHistory) {
                        JOptionPane.showMessageDialog(this, "받은 금액은 올바른 숫자로 입력해 주세요.");
                    }
                    return;
                }

                if (paidMoney < payPerPerson) {
                    int lack = payPerPerson - paidMoney;
                    resultInfoLabel.setForeground(new Color(220, 38, 38));
                    resultInfoLabel.setText("받은 금액이 " + nf.format(lack) + "원 부족합니다!");
                    clearResultFields();
                    if (saveHistory) {
                        JOptionPane.showMessageDialog(this,
                                "받은 금액이 " + nf.format(lack) + "원 부족합니다.",
                                "금액 부족", JOptionPane.WARNING_MESSAGE);
                    }
                    return;
                }

                targetMoney = paidMoney - payPerPerson;
                resultInfoLabel.setForeground(new Color(21, 128, 61));
                if (people == 1) {
                    resultInfoLabel.setText("거스름돈: " + nf.format(targetMoney) + "원 (받음 " + nf.format(paidMoney) + "원)");
                    logEntry = "[" + now + "] POS" + orderTag + " | " + nf.format(payPerPerson)
                            + "원 (받음 " + nf.format(paidMoney) + ") -> 거스름 " + nf.format(targetMoney) + "원";
                } else {
                    resultInfoLabel.setText(people + "명 중 1인 거스름돈: " + nf.format(targetMoney) + "원");
                    logEntry = "[" + now + "] 더치(" + people + "명)" + orderTag + " | 1인 " + nf.format(payPerPerson)
                            + "원 -> 거스름 " + nf.format(targetMoney) + "원";
                }
            } else {
                targetMoney = payPerPerson;
                resultInfoLabel.setForeground(new Color(180, 83, 9));
                if (people == 1) {
                    resultInfoLabel.setText("금액 분할 결과: " + nf.format(targetMoney) + "원");
                    logEntry = "[" + now + "] 분할" + orderTag + " | " + nf.format(targetMoney) + "원 화폐 교환";
                } else {
                    resultInfoLabel.setText(people + "명 더치페이 (1인당 " + nf.format(targetMoney) + "원 분할)");
                    logEntry = "[" + now + "] 더치(" + people + "명)" + orderTag + " | 총 " + nf.format(baseMoney)
                            + "원 -> 1인 " + nf.format(targetMoney) + "원";
                }
            }

            // 가장 큰 화폐 단위부터 개수 계산
            int money = targetMoney;
            int res;
            int billCount = 0;
            int coinCount = 0;

            for (int i = 0; i < unit.length; i++) {
                res = money / unit[i];
                tf[i].setText(Integer.toString(res));
                if (res > 0) {
                    money = money % unit[i];
                    tf[i].setBackground(new Color(254, 249, 195));
                    tf[i].setFont(new Font("맑은 고딕", Font.BOLD, 12));
                } else {
                    tf[i].setBackground(Color.WHITE);
                    tf[i].setFont(new Font("맑은 고딕", Font.PLAIN, 12));
                }

                String unitWord = (unit[i] >= 1000) ? "장" : "개";
                subLabels[i].setText(unitWord + "  (" + nf.format((long) res * unit[i]) + "원)");

                if (unit[i] >= 1000) billCount += res;
                else coinCount += res;
            }

            totalCountLabel.setText("총 화폐 수량: 지폐 " + billCount + "장, 동전 "
                    + coinCount + "개 (합계 " + (billCount + coinCount) + "개)");

            if (saveHistory) {
                historyModel.add(0, logEntry);
            }
        }

        private void clearResultFields() {
            for (int i = 0; i < tf.length; i++) {
                tf[i].setText("");
                tf[i].setBackground(Color.WHITE);
                String unitWord = (unit[i] >= 1000) ? "장" : "개";
                subLabels[i].setText(unitWord + "  (0원)");
            }
            totalCountLabel.setText("총 화폐 수량: 지폐 0장, 동전 0개 (합계 0개)");
        }

        private void resetAll() {
            paidField.setText("");
            dutchSlider.setValue(1);
            historyModel.clear();
            clearMenu();
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}