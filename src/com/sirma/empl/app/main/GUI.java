package com.sirma.empl.app.main;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import com.sirma.empl.proc.*;

/**
 * Simple UI to select CSV file with employees working time by projects
 * and to display the employees pair worked time.
 *
 * @author Petya Docheva
 *
 */
public class GUI implements ActionListener {

	JLabel label;
	JLabel errMsg;
	DefaultTableModel model;

	public GUI() {
		initGUI();
	}

	public static void main(String[] args) {
		new GUI();
	}

	private void initGUI() {
		JFrame.setDefaultLookAndFeelDecorated(true);
		JFrame frame = new JFrame();
		frame.setTitle("Employees Pair Worked Time");
		frame.setSize(1200, 800);
		frame.setResizable(true);
		frame.setVisible(true);
		frame.setAlwaysOnTop(false);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panel = new JPanel();
		frame.add(panel, BorderLayout.NORTH);
		panel.setBorder(new EmptyBorder(10, 1, 20, 1));

		label = new JLabel("No file selected");
		panel.add(label);
		JButton button = new JButton("Browse...");
		button.addActionListener(this);
		panel.add(button);
		errMsg = new JLabel();
		panel.add(errMsg, BorderLayout.SOUTH);

		JTable table = new JTable();
		JScrollPane scrollPnl = new JScrollPane(table, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPnl.setBorder(new EmptyBorder(50, 1, 1, 1));
		frame.add(scrollPnl, BorderLayout.SOUTH);
		frame.pack();

		table.getTableHeader().setResizingAllowed(true);
		table.getTableHeader().setReorderingAllowed(true);
		table.setShowHorizontalLines(true);
		table.setShowVerticalLines(true);
		table.setRowSelectionAllowed(true);
		table.setColumnSelectionAllowed(false);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setAutoCreateColumnsFromModel(true);

		model = new DefaultTableModel() {
			private static final long serialVersionUID = 1L;

			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }			
		};
		table.setModel(model);
		model.addColumn("Employee ID #1");
		model.addColumn("Employee ID #2");
		model.addColumn("Project ID");
		model.addColumn("Days Worked");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		JFileChooser fileChooser = new JFileChooser();
		FileNameExtensionFilter filter = new FileNameExtensionFilter("csv", "csv");
		fileChooser.setFileFilter(filter);

		int returnValue = fileChooser.showOpenDialog(null);
		if (returnValue == JFileChooser.APPROVE_OPTION) {
			File selFile = fileChooser.getSelectedFile();

			try {
				label.setText(selFile.getCanonicalPath());
				model.setRowCount(0);
				errMsg.setText("");
				String fileName = selFile.getCanonicalPath();
				String fileExt = AbstractEmployeesProcessor.getFileExtension(fileName);

				if (fileExt != null && fileExt.equals("csv")) {
					EmployeesProcessor proc = new EmployeesCSVProcessor();
					List<EmployeesPairTime> pairLst = proc.process(fileName);
					for (EmployeesPairTime ept: pairLst) {
						Object[] rowData = new Object[4];
						rowData[0] = ept.getEmplId1();
						rowData[1] = ept.getEmplId2();
						rowData[2] = ept.getProjectId();
						rowData[3] = ept.getWorkDays();
						model.insertRow(model.getRowCount(), rowData);
					}
				}
				else {
					errMsg.setText("Unsupported file type.");
				}

			} catch (IOException e1) {
				errMsg.setText("Un error has occurred: " + e1.getMessage());
			}

	    }		
	}

}
