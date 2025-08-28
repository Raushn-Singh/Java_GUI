package com.training.ducat.dao.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.training.ducat.dao.StudentDao;
import com.training.ducat.model.Student;
import com.training.ducat.ui.EmailVarificationUi;
import com.training.ducat.util.ConnectionFactory;
import com.training.ducat.util.JavaMailApi;

public class StudentDaoImpl implements StudentDao {

	private static boolean isTableCreated;
	static {
		isTableCreated=false;
	}
	private void createTable()
	{
		final String QUERY="""
				create table if not exists students(
					ducatId int primary key auto_increment,
					name varchar(50),
					gender char(1),
					mobileNo bigint not null,
					email varchar(50) unique not null,
					password varchar(20) not null,
					marks float,
					fee double,
					isMember boolean,
					registeredAt date,
					joinedAt timestamp default(CURRENT_TIMESTAMP)
				);
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				Statement st = con.createStatement();
			)
		{
			st.execute(QUERY);
			System.out.println("Table Created!");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public StudentDaoImpl()
	{
		if(!isTableCreated)
			createTable();
	}
	
	
	@Override
	public int addStudent(Student student) {
		
		boolean validateEmail = validateEmail(student.getEmail());
		if(!validateEmail)
			throw new RuntimeException("Email not verified!");
		
		final String QUERY="""
				insert into 
				students(name,gender,mobileNo,email,password,marks,fee,isMember,registeredAt,joinedAt) 
				values(?,?,?,?,?,?,?,?,?,?);
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement(QUERY);
			)
		{
			ps.setString(1, student.getName());
			ps.setString(2, String.valueOf(student.getGender()));
			ps.setLong(3, student.getMobileNo());
			ps.setString(4, student.getEmail());
			ps.setString(5, student.getPassword());
			ps.setFloat(6, student.getMarks());
			ps.setDouble(7, student.getFee());
			ps.setBoolean(8, student.isMember());
			ps.setDate(9, Date.valueOf(student.getRegisteredAt())); // java.sql.Date <-> java.time.LocalDate 
			ps.setTimestamp(10, Timestamp.valueOf(student.getJoinedAt()));
			
			System.out.println(ps);
			int rowsAffected=ps.executeUpdate();// DML -> insert,update,delete
			return rowsAffected;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public boolean updateSudent(int ducatId, Student student) {
		final String QUERY="""
				update students set 
				name=?,gender=?,mobileNo=?,email=?,password=?,marks=?,fee=?,isMember=?
				where ducatId=?;
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement(QUERY);
			)
		{
			ps.setString(1, student.getName());
			ps.setString(2, String.valueOf(student.getGender()));
			ps.setLong(3, student.getMobileNo());
			ps.setString(4, student.getEmail());
			ps.setString(5, student.getPassword());
			ps.setFloat(6, student.getMarks());
			ps.setDouble(7, student.getFee());
			ps.setBoolean(8, student.isMember());
			ps.setInt(9, ducatId);
			
			
			System.out.println(ps);
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteStudentById(int ducatId) {
		final String QUERY="""
				delete from students where ducatId=?;
				""";
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement(QUERY);
			)
		{
			
			ps.setInt(1,ducatId);
			System.out.println(ps);
			return ps.executeUpdate()>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Student> getAllStudents() {
		List<Student> students=null;
		try(Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement("select * from students;");
			)
		{
			students=new ArrayList<Student>();
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Student stu=new Student();
				stu.setDucatId(rs.getInt(1));
				stu.setName(rs.getString(2));
				stu.setGender(rs.getString(3).charAt(0));
				stu.setMobileNo(rs.getLong(4));
				stu.setEmail(rs.getString(5));
				stu.setPassword(rs.getString(6));
				stu.setMarks(rs.getFloat(7));
				stu.setFee(rs.getDouble(8));
				stu.setMember(rs.getBoolean(9));
				stu.setRegisteredAt(rs.getDate(10).toLocalDate());
				stu.setJoinedAt(rs.getTimestamp(11).toLocalDateTime());
				students.add(stu);
			}
			rs.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return students;
	}

	@Override
	public Student getStudentById(int ducatId) {
		
		Student stu=null;
		try(Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement("select * from students where ducatid=? limit 1");
			)
		{
			ps.setInt(1, ducatId);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				stu=new Student();
				stu.setDucatId(rs.getInt(1));
				stu.setName(rs.getString(2));
				stu.setGender(rs.getString(3).charAt(0));
				stu.setMobileNo(rs.getLong(4));
				stu.setEmail(rs.getString(5));
				stu.setPassword(rs.getString(6));
				stu.setMarks(rs.getFloat(7));
				stu.setFee(rs.getDouble(8));
				stu.setMember(rs.getBoolean(9));
				stu.setRegisteredAt(rs.getDate(10).toLocalDate());
				stu.setJoinedAt(rs.getTimestamp(11).toLocalDateTime());
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return stu;
	}
        
        
	@Override
	public Student getStudentByEmail(String email) {
		Student stu=null;
		try(Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement("select * from students where email=? limit 1");
			)
		{
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				stu=new Student();
				stu.setDucatId(rs.getInt(1));
				stu.setName(rs.getString(2));
				stu.setGender(rs.getString(3).charAt(0));
				stu.setMobileNo(rs.getLong(4));
				stu.setEmail(rs.getString(5));
				stu.setPassword(rs.getString(6));
				stu.setMarks(rs.getFloat(7));
				stu.setFee(rs.getDouble(8));
				stu.setMember(rs.getBoolean(9));
				stu.setRegisteredAt(rs.getDate(10).toLocalDate());
				stu.setJoinedAt(rs.getTimestamp(11).toLocalDateTime());
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
               
        @Override
	public String[] getAllColumns() {
		
		String[] columns=null;
		try (Connection con = ConnectionFactory.getMySqlConnection();
				PreparedStatement ps=con.prepareStatement("select * from students limit 1;");
				ResultSet rs = ps.executeQuery();
			)
		{
			ResultSetMetaData rsmd = rs.getMetaData();
			columns=new String[rsmd.getColumnCount()];
			
			for (int i = 0; i < columns.length; i++) {
				columns[i]=rsmd.getColumnName(i+1);
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		return columns;
	}
	public void checkVersion()
	{
		try(Connection con = ConnectionFactory.getMySqlConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery("select version();")
			)
		{
			rs.next();
			System.out.println("We are using MySQL :"+rs.getString(1));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public boolean validateEmail(String email) {
		String appName = "JavaMail";
		
		int minutes = 10;
		String logoUrl = "https://example.com/logo.png";
		String nowDate = java.time.LocalDate.now().toString();
		int year = java.time.Year.now().getValue();
		final String SUBJECT="email verification Mail!";
		StringBuilder otp=new StringBuilder();
		for (int i = 0; i < 6; i++) {
			int num=(int) Math.floor(Math.random()*10);
			otp.append(num);
		}
		System.out.println("OTP : "+otp);
		final String BODY = """
				<!doctype html>
				<html lang="en" xmlns="http://www.w3.org/1999/xhtml">
				<head>
				  <meta charset="utf-8">
				  <title>%s – Your OTP</title>
				  <meta name="viewport" content="width=device-width, initial-scale=1">
				  <!--[if mso]>
				  <style type="text/css">
				    body, table, td {font-family: Arial, sans-serif !important;}
				  </style>
				  <![endif]-->
				  <style>
				    body { margin:0; padding:0; background:#f5f7fb; }
				    img { border:0; outline:none; text-decoration:none; }
				    table { border-collapse:collapse !important; }
				    a { text-decoration:none; }

				    @media (prefers-color-scheme: dark) {
				      body, .bg { background:#0f1115 !important; }
				      .card { background:#171a21 !important; border-color:#242938 !important; }
				      .muted { color:#a7b0c0 !important; }
				      .title { color:#eef1f7 !important; }
				      .otp-box { background:#0f1115 !important; border-color:#2c3445 !important; color:#ffffff !important; }
				      .btn { background:#4f7dff !important; color:#ffffff !important; }
				    }

				    @media screen and (max-width: 600px) {
				      .container { width:100%% !important; }
				      .content { padding:24px !important; }
				      .otp { font-size:26px !important; letter-spacing:10px !important; }
				    }
				  </style>
				</head>
				<body class="bg" style="background:#f5f7fb;">

				  <div style="display:none; overflow:hidden; line-height:1px; opacity:0; max-height:0; max-width:0;">
				    Your %s one-time passcode is %s. It expires in %s minutes.
				  </div>

				  <table role="presentation" width="100%%" cellpadding="0" cellspacing="0" class="bg" style="background:#f5f7fb;">
				    <tr>
				      <td align="center" style="padding:32px 16px;">
				        <table role="presentation" width="600" cellpadding="0" cellspacing="0" class="container" style="width:600px; max-width:100%%;">
				          <tr>
				            <td align="left" style="padding:0 8px 16px 8px;">
				              <table role="presentation" width="100%%">
				                <tr>
				                  <td align="left" style="font:600 18px/1.2 'Segoe UI', Roboto, Arial, sans-serif; color:#111827;">
				                    <img src="%s" width="32" height="32" alt="%s logo" style="vertical-align:middle; border-radius:6px; display:inline-block;">
				                    <span style="display:inline-block; margin-left:8px; vertical-align:middle;">%s</span>
				                  </td>
				                  <td align="right" style="font:500 13px/1 'Segoe UI', Roboto, Arial, sans-serif; color:#6b7280;">
				                    %s
				                  </td>
				                </tr>
				              </table>
				            </td>
				          </tr>

				          <tr>
				            <td class="card" style="background:#ffffff; border:1px solid #e6e8f0; border-radius:14px; box-shadow:0 6px 24px rgba(17,24,39,0.06);">
				              <table role="presentation" width="100%%">
				                <tr>
				                  <td class="content" style="padding:32px;">
				                    <h1 class="title" style="margin:0 0 8px 0; font:700 22px/1.25 'Segoe UI', Roboto, Arial, sans-serif; color:#0f172a;">
				                      Your One-Time Passcode
				                    </h1>
				                    <p class="muted" style="margin:0 0 20px 0; font:400 14px/1.6 'Segoe UI', Roboto, Arial, sans-serif; color:#64748b;">
				                      Use this code to complete your sign-in to <strong>%s</strong>. This code will expire in <strong>%s minutes</strong>.
				                    </p>

				                    <table role="presentation" align="center" cellpadding="0" cellspacing="0" style="margin:24px auto;">
				                      <tr>
				                        <td class="otp-box" style="font:700 28px/1 'Segoe UI', Roboto, Arial, sans-serif; color:#111827; background:#f1f5ff; border:1px solid #dbe3ff; border-radius:12px; text-align:center; padding:14px 22px; letter-spacing:12px;">
				                          %s
				                        </td>
				                      </tr>
				                    </table>

				                    <table role="presentation" align="center" cellpadding="0" cellspacing="0" style="margin:12px auto 0;">
				                      <tr>
				                        <td>
				                          <a href="%s" class="btn"
				                             style="display:inline-block; font:600 14px/1 'Segoe UI', Roboto, Arial, sans-serif; color:#ffffff; background:#3b82f6; padding:12px 18px; border-radius:10px;">
				                            Verify & Continue
				                          </a>
				                        </td>
				                      </tr>
				                    </table>

				                    <p class="muted" style="margin:24px 0 0 0; font:400 13px/1.6 'Segoe UI', Roboto, Arial, sans-serif; color:#6b7280;">
				                      Didn’t request this code? You can safely ignore this email. For help, contact
				                      <a href="mailto:%s" style="color:#3b82f6;">%s</a>.
				                    </p>

				                    <p class="muted" style="margin:12px 0 0 0; font:400 12px/1.6 'Segoe UI', Roboto, Arial, sans-serif; color:#94a3b8;">
				                      Code: <span style="font-family:SFMono-Regular,Consolas,'Liberation Mono',Menlo,monospace;">%s</span> • Expires: %s
				                    </p>
				                  </td>
				                </tr>
				              </table>
				            </td>
				          </tr>

				          <tr>
				            <td align="center" style="padding:18px 8px 0 8px;">
				              <p class="muted" style="margin:0; font:400 12px/1.6 'Segoe UI', Roboto, Arial, sans-serif; color:#94a3b8;">
				                © %s %s • %s
				              </p>
				              <p class="muted" style="margin:6px 0 0 0; font:400 12px/1.6 'Segoe UI', Roboto, Arial, sans-serif; color:#94a3b8;">
				                <a href="%s" style="color:#94a3b8; text-decoration:underline;">Manage notifications</a> •
				                <a href="%s" style="color:#94a3b8; text-decoration:underline;">Privacy</a>
				              </p>
				            </td>
				          </tr>

				          <tr><td style="height:24px;"></td></tr>
				        </table>
				      </td>
				    </tr>
				  </table>
				</body>
				</html>
				"""
.formatted(
    appName,              
    appName, otp, minutes, 
    logoUrl, appName, appName, nowDate,
    appName, minutes, otp,
    "https://example.com/verify", // verifyUrl
    "support@example.com", "support@example.com", // support email
    otp, "2025-08-21 10:00 AM", 
    year, appName, "Company Address", // footer
    "https://example.com/manage", "https://example.com/privacy" // footer links
);

		JavaMailApi.sendMail(email, SUBJECT, BODY);
		System.out.println("Enter OTP :");
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
                
		try {
			String entered = br.readLine().trim();
                        String enteredOtp= new EmailVarificationUi().recieveEmailVarification().trim();
			return enteredOtp.equals(otp.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}
}
