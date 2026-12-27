import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CertificateSystem extends JFrame {
    static ArrayList<Request> list = new ArrayList<>();
    JTextField id,name,search;
    JComboBox<String> cert;
    JTable table;
    DefaultTableModel model;

    CertificateSystem() {
        setTitle("Certificate Request System");
        setSize(700,450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        login();
    }

    JTextField field() {
        JTextField f=new JTextField();
        f.setPreferredSize(new Dimension(120,25));
        return f;
    }

    void login() {
        JTextField u=field();
        JPasswordField p=new JPasswordField();
        p.setPreferredSize(new Dimension(120,25));
        JButton b=new JButton("LOGIN");

        JPanel x=new JPanel(new GridBagLayout());
        GridBagConstraints g=new GridBagConstraints();
        g.insets=new Insets(8,8,8,8);

        g.gridx=0; g.gridy=0;
        x.add(new JLabel("Username"),g);
        g.gridx=1; x.add(u,g);
        g.gridx=0; g.gridy=1;
        x.add(new JLabel("Password"),g);
        g.gridx=1; x.add(p,g);
        g.gridy=2; x.add(b,g);

        b.addActionListener(e->{
            String a=u.getText();
            String c=new String(p.getPassword());
            if(a.equals("student")&&c.equals("1234"))
                student();
            else if(a.equals("admin")&&c.equals("1234"))
                admin();
            else
                JOptionPane.showMessageDialog(this,"Invalid Login");
        });

        JPanel main=new JPanel(new BorderLayout());
        main.add(new JLabel("CERTIFICATE REQUEST SYSTEM",
            SwingConstants.CENTER),BorderLayout.NORTH);
        main.add(x,BorderLayout.CENTER);
        setContentPane(main); revalidate();
    }

    void student() {
        id=field(); name=field();
        cert=new JComboBox<>(new String[]{
            "Bonafide","Study","Transfer"});
        JButton s=new JButton("SUBMIT");
        JButton t=new JButton("MY STATUS");
        JButton l=new JButton("LOGOUT");

        JPanel x=new JPanel(new GridBagLayout());
        GridBagConstraints g=new GridBagConstraints();
        g.insets=new Insets(7,7,7,7);
        g.anchor=GridBagConstraints.WEST;

        g.gridx=0;g.gridy=0;x.add(new JLabel("Student ID"),g);
        g.gridx=1;x.add(id,g);
        g.gridx=0;g.gridy=1;x.add(new JLabel("Name"),g);
        g.gridx=1;x.add(name,g);
        g.gridx=0;g.gridy=2;x.add(new JLabel("Certificate"),g);
        g.gridx=1;x.add(cert,g);
        g.gridx=0;g.gridy=3;x.add(s,g);
        g.gridx=1;x.add(t,g);

        s.addActionListener(e->submit());
        t.addActionListener(e->status());
        l.addActionListener(e->login());

        JPanel main=new JPanel(new BorderLayout());
        main.add(new JLabel("STUDENT DASHBOARD",
            SwingConstants.CENTER),BorderLayout.NORTH);
        main.add(x,BorderLayout.CENTER);
        main.add(l,BorderLayout.SOUTH);
        setContentPane(main); revalidate();
    }

    void submit() {
        if(id.getText().isEmpty()||name.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,"Fill all details");
            return;
        }
        String r="CR"+String.format("%03d",list.size()+1);
        list.add(new Request(r,id.getText(),name.getText(),
            cert.getSelectedItem()+"","Pending"));
        JOptionPane.showMessageDialog(this,
            "Request Submitted!\nID: "+r);
        id.setText("");name.setText("");
    }

    void status() {
        String s=JOptionPane.showInputDialog(this,"Student ID");
        if(s==null)return;
        String out="";
        for(Request r:list)
            if(r.sid.equalsIgnoreCase(s))
                out+=r.id+" | "+r.cert+" | "+r.status+"\n";
        JOptionPane.showMessageDialog(this,
            out.isEmpty()?"No requests":out);
    }

    void admin() {
    model=new DefaultTableModel(
        new String[]{"ID","Student","Certificate","Status"},0);
    table=new JTable(model);
    search=field();

    JButton f=new JButton("SEARCH");
    JButton a=new JButton("APPROVE");
    JButton r=new JButton("REJECT");
    JButton q=new JButton("REFRESH");
    JButton l=new JButton("LOGOUT");

    f.addActionListener(e->search());
    a.addActionListener(e->update("Approved"));
    r.addActionListener(e->update("Rejected"));
    q.addActionListener(e->load());
    l.addActionListener(e->login());

    JPanel top=new JPanel();
    top.add(new JLabel("Student ID"));
    top.add(search);
    top.add(f);

    JPanel bot=new JPanel();
    bot.add(a);
    bot.add(r);
    bot.add(q);
    bot.add(l);

    JPanel north=new JPanel(new BorderLayout());
    north.add(new JLabel("ADMIN DASHBOARD",
        SwingConstants.CENTER),BorderLayout.NORTH);
    north.add(top,BorderLayout.CENTER);

    JPanel main=new JPanel(new BorderLayout());
    main.add(north,BorderLayout.NORTH);
    main.add(new JScrollPane(table),BorderLayout.CENTER);
    main.add(bot,BorderLayout.SOUTH);

    setContentPane(main);
    revalidate();
    load();
}

    void load() {
        model.setRowCount(0);
        for(Request r:list)
            model.addRow(new Object[]{
                r.id,r.sid,r.cert,r.status});
    }

    void search() {
        model.setRowCount(0);
        for(Request r:list)
            if(r.sid.equalsIgnoreCase(search.getText()))
                model.addRow(new Object[]{
                    r.id,r.sid,r.cert,r.status});
    }

    void update(String s) {
        int n=table.getSelectedRow();
        if(n<0) {
            JOptionPane.showMessageDialog(
                this,"Select a request");
            return;
        }
        String x=model.getValueAt(n,0)+"";
        for(Request r:list)
            if(r.id.equals(x))r.status=s;
        load();
        JOptionPane.showMessageDialog(this,"Request "+s);
    }

    public static void main(String[] args) {
        new CertificateSystem().setVisible(true);
    }
}

class Request {
    String id,sid,name,cert,status;
    Request(String a,String b,String c,String d,String e) {
        id=a;sid=b;name=c;cert=d;status=e;
    }
}