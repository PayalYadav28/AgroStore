package com.example.demo.controller;

import java.util.ArrayList;



import java.util.List;
import java.util.Optional;

import org.apache.taglibs.standard.lang.jstl.test.beans.PublicBean1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.bean.Cart;
import com.example.demo.bean.Client;
import com.example.demo.bean.Contact;
import com.example.demo.bean.Email;
import com.example.demo.bean.Farminstruments;
import com.example.demo.bean.Fertilizers;
import com.example.demo.bean.FinalOrders;
import com.example.demo.bean.Login;
import com.example.demo.bean.Pesticides;
import com.example.demo.bean.Product;
import com.example.demo.bean.Rent;
import com.example.demo.bean.RentOrders;
import com.example.demo.bean.Rentinstruments;
import com.example.demo.bean.SeedProducts;

import com.example.demo.bean.Tonics;
import com.example.demo.bean.User;
import com.example.demo.dao.CartRepository;
import com.example.demo.dao.ClientRepository;
import com.example.demo.dao.ContactRepository;
import com.example.demo.dao.FertlizerRepository;
import com.example.demo.dao.FinalOrdersRepository;
import com.example.demo.dao.InstruRepository;
import com.example.demo.dao.LoginRepository;
import com.example.demo.dao.PestRepository;
import com.example.demo.dao.ProductRepository;
import com.example.demo.dao.RentInstrReposirory;
import com.example.demo.dao.RentOrdersRepository;
import com.example.demo.dao.RentRepository;
import com.example.demo.dao.SeedProductRepository;
import com.example.demo.dao.TonicRepository;
import com.example.demo.dao.UserRepository;
import com.mysql.cj.Session;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class AgroController {
	
	
	@RequestMapping("/index")
	public String index() {
		
		
		return "index";
		
	}
	
	
	

	@GetMapping("/register")
	public String register() {
		
		
		return "register";
		
	}
	
	@Autowired
	UserRepository uR;
	
	
	@PostMapping("/register")
	public String create(@ModelAttribute User u,HttpSession session) throws MessagingException {
		
		try {
		User user=uR.save(u);
		
		  
		  
		if(user!=null) {
			 MimeMessage messege=javaMailSender.createMimeMessage();
			  MimeMessageHelper helper=new MimeMessageHelper(messege);
			  helper.setFrom("carrentalmanagementcompany@gmail.com\r\n"
			  		+ "");
			  helper.setTo(u.getEmail());
			  helper.setSubject("Registration Success");
			  helper.setText("Dear [Customer],\r\n"
			  		+ "\r\n"
			  		+ "Registration Successfully !!!..\r\n"
			  		+ "\r\n"
			  		+ "Best regards,\r\n"
			  		+ "[Agrostore]");
			 
			  System.out.println("email");
			  javaMailSender.send(messege);
			System.out.println("insert");
			session.setAttribute("reg-success","Registration Successfully");
			
			return "redirect:index";
		}
		}catch(DataIntegrityViolationException e){
			System.out.println("wrong!");
			session.setAttribute("failed-msg","Email Id already exists!!");
			return "register";
		}
		 catch(MailSendException e) {
			  System.out.println(e);
			  System.out.println("hi");
			  e.printStackTrace();
			  
		  }
				 
		return "redirect:index"; 		
		
	}
	
	@GetMapping("/login")
	public String login() {
		
		
		return "login";
		
	}
	@PostMapping("/login")
	public String login(User u,HttpSession session,String login_time) {
		System.out.println(u.getEmail());
	    System.out.println(u.getPassword());
		
        Iterable<User> itr=uR.findAll();
		
          
         
		
		int count=0;
		for(User u1:itr) {
			System.out.println(u1.getEmail());
			if(u1.getEmail().equals(u.getEmail()) &&(u1.getPassword().equals(u.getPassword()))) {
				Optional<User> optional=uR.findById(u1.getUser_ID());
				User user=optional.get();
				System.out.println(user);
				System.out.println("login");
				
				session.setAttribute("user",u1);
				System.out.println(login_time);
				session.setAttribute("time", login_time);
				System.out.println(u1.getUsername());
			    if(u.getEmail().equals("payalyadav2814@gmail.com")) {
			    	return "adminhome";
			    }
			    else {
				return "redirect:/index";
				
				
			}}else {
				
				count++;
				
			}
		}
		
		if(count>0) {
			System.out.print("failed");
			session.setAttribute("failedlogin", "Invalid email or password");
			return "login";
		}
		
		return "login";
		
		
		
	}
	@RequestMapping("loginuser")
	public String loginuser(HttpSession session) {
		session.setAttribute("failed", "Please Login !!...");
		
		return "login";
	}
	
	@Autowired
	ContactRepository conR;
	

	@RequestMapping("/contact")
	public String contact() {
		
		
		return "contact";
	}
	@PostMapping("/contact")
	public String contact(Contact c) {
		
		conR.save(c);
		return "contact";
	}
	
	@Autowired
	PestRepository pR;
	
	@RequestMapping("/pesticides")
	public String pesticides(HttpSession session) {
		
		List<Pesticides> pest=new ArrayList<>();
		for(Pesticides p:pR.findAll()) {
			
			pest.add(p); 
		}
		
		session.setAttribute("pesticides",pest);
		return "pesticides";
	}
	
	
	@Autowired
	InstruRepository iR;
	
	@RequestMapping("/farminstrument")
	public String farminstrument(HttpSession session) {
		
		List<Farminstruments> instr=new ArrayList<>();
		for(Farminstruments fr:iR.findAll()) {
			
			instr.add(fr); 
		}
		
		session.setAttribute("farminstruments",instr);
		
		return "farminstrument";
		
	}
	
	@Autowired
	RentInstrReposirory riR;
	
	
	@RequestMapping("/rentinstrument")
	public String rentinstrument(HttpSession session) {
		
		List<Rentinstruments> rinstr=new ArrayList<>();
		for(Rentinstruments ri:riR.findAll()) {
			
			rinstr.add(ri); 
		}
		
		session.setAttribute("rentinstruments",rinstr);
		
		return "rentinstrument";
		
	}
	
	@Autowired
	TonicRepository tR;
	
	@RequestMapping("/tonics")
	public String tonic(Tonics t,HttpSession session) {
      
		List<Tonics> tonics=new ArrayList<>();
		for(Tonics tonic:tR.findAll()) {
			
			tonics.add(tonic); 
		}
		
		session.setAttribute("tonics",tonics);
		
		
		return "tonics";
	}
	
	@Autowired
	SeedProductRepository sR;
	
	@RequestMapping("/seedproducts")
	public String seedproducts(HttpSession session) {
		
		List<SeedProducts> seeds=new ArrayList<>();
		for(SeedProducts seed:sR.findAll()) {
			
			seeds.add(seed); 
		}
		
		session.setAttribute("seedProducts",seeds);
		return "seedproducts";
	}
	
	
	
	
	
	@Autowired 
	FertlizerRepository fR;
	
	@RequestMapping("/fertilizers")
	public String fertilizers(Fertilizers f,HttpSession session) {
		
		List<Fertilizers> fertilizers=new ArrayList<>();
		for(Fertilizers fertilizer:fR.findAll()) {
			
			fertilizers.add(fertilizer); 
		}
		
		session.setAttribute("fertilizers",fertilizers);
		
		return "fertilizers";
	}
	
	
	@Autowired
	ProductRepository pr;
	
	@RequestMapping("/product-details")
	public String productdetails(Product p,HttpSession session) {
		
	
		
		session.setAttribute("products", p);
		
		return "product-details";
		
	}
	
//	@Autowired
//	CartRepository cR;
//	
//	@RequestMapping("/cart")
//	public String cart(Cart c,HttpSession session) {
//		
//		
//		
//		List<Cart> cart=new ArrayList<>();
//		int count=0;
//		
//		
//		//cR.save(c);
//		for(Cart ca:cR.findAll()) {
//		 System.out.println("for");
//				if(ca.getUid()==c.getUid() ) {
//					
//					System.out.println("Hello1");
//					
//					System.out.println(c.getQuantity());
//					if(c.getName().equals(ca.getName())) {
//						System.out.println("Hello");
//						Optional<Cart> op=cR.findById(ca.getId());
//						Cart c1=op.get();
//						int quantity=ca.getQuantity();
//						quantity=quantity+1;
//						System.out.println(quantity);
//						c1.setQuantity(quantity);
//						
//						cR.save(c1);
//						cart.add(ca);
//						
//					
//				}
//		}
//		
//		}
//	
//		
//		
//		session.setAttribute("cart", cart);
//	
//		
//		return "cart";
//	}
//
	
	
	@Autowired
	CartRepository cR;
//	
//	@RequestMapping("/cart")
//	public String cart(Cart c,HttpSession session) {
//		
//		
//		System.out.println(c.getId());
//		List<Cart> cart=new ArrayList<>();
//		for(Cart ca:cR.findAll()) {
//			
//			if(ca.getUserid()==c.getUserid()) {
//				if(ca.getName().equals(c.getName())) {
//					Optional<Cart> op=cR.findById(ca.getId());
//					Cart c1=op.get();
//					c1.setQuantity(c.getQuantity()+1);
//					cR.save(c1);
//					
//					
//				}else {
//					cR.save(c);
//					
//				}
//				
//			}
//			
//			cart.add(ca);
//			 
//		}
//		session.setAttribute("cart", cart);
//		
//		return "cart";
//		
//	}
	
	@RequestMapping("/carts")
	public String carts(HttpSession session) {
		
		  
        int sum=0;
        int total=0;
        List<Cart> cart1=new ArrayList<>();
		for(Cart car:cR.findAll()) {
			sum=sum+Integer.parseInt(car.getPrice());
			total=sum*(car.getQuantity());
			System.out.println(total);
			cart1.add(car); 
			
		}
		System.out.println(total);
		session.setAttribute("sum",sum);
		session.setAttribute("total",total);
		
        session.setAttribute("cart",cart1);
		return "cart";
	}
	
	
	
	 @RequestMapping("/cart")
	    public String addToCart(Cart c,HttpSession session) {
	        // Fetch the shopping cart by UID
	       	        
	        // Check if the product already exists in the cart
		 List<Cart> cart=new ArrayList<>();
	        boolean productFound = false;
	        for (Cart item : cR.findAll()) {
	        	if(item.getUserid()==c.getUserid()) {
	            if (item.getName().equals(c.getName())) {
	                // Product exists, update the quantity
	                item.setQuantity(item.getQuantity() + 1);
	                productFound = true;
	                cR.save(item);
	                cart.add(c);
	                break;
	                
	            }
	        	}
	        }
	        	
	        
	        // If product is not found in the cart, create a new cart item
	        if (!productFound) {
	           cR.save(c);
	           cart.add(c);
	        }
	        
	       
	        int sum=0;
	        int total=0;
	        List<Cart> cart1=new ArrayList<>();
			for(Cart car:cR.findAll()) {
				System.out.println("pro price"+car.getPrice());
				sum=sum+(Integer.parseInt(car.getPrice())*car.getQuantity());
				
				System.out.println("sum"+sum);
				System.out.println("total"+total);
				cart1.add(car); 
				
			}
			System.out.println(total);
			System.out.println(sum);
			session.setAttribute("sum",sum);
			session.setAttribute("total",total);
			
	        session.setAttribute("cart",cart1);
	        return "cart";
	    }
	 
	@Autowired
	
	LoginRepository loR;
	 
	@RequestMapping("/logout")
	public String logout(Login l,HttpServletRequest request,HttpServletResponse response) {
		
		loR.save(l);
		
		HttpSession session=request.getSession();
		
		session.removeAttribute("user");
		
		return "redirect:/index";
	}
	
	
	
	
	
	@RequestMapping("/delete")
	public String delete(Cart c,HttpServletRequest request,HttpServletResponse response) {
		
		
		List<Cart> cart=new ArrayList<Cart>();
		System.out.println(c.getId());
		cR.deleteById(c.getId());
		for(Cart ca:cR.findAll()) {
			cart.add(ca);
		}
		
		 
		
		HttpSession session=request.getSession();
		session.setAttribute("cart",cart);
		int sum=0;
        int total=0;
        List<Cart> cart1=new ArrayList<>();
		for(Cart car:cR.findAll()) {
			System.out.println("pro price"+car.getPrice());
			sum=sum+(Integer.parseInt(car.getPrice())*car.getQuantity());
			
			System.out.println("sum"+sum);
			System.out.println("total"+total);
			cart1.add(car); 
			
		}
		System.out.println(total);
		System.out.println(sum);
		session.setAttribute("sum",sum);
		
		return "cart";
		
	}
	
	@Autowired
	RentRepository rR;
	
	
	@RequestMapping("/rent")
	public String rent(Product p,HttpSession session)
	{
		
		session.setAttribute("products", p);
		
		return "rent";
		
	}	
	@PostMapping("/rent")
	public String rent(Rent r,HttpSession session)
	{
		rR.save(r);
		 int sum=0;
	        int total=0;
	        System.out.println(r.getPrice());
	        List<Rent> rent=new ArrayList<>();
			for(Rent r1:rR.findAll()) {
				sum=sum+(Integer.parseInt(r1.getPrice()));
				System.out.println(sum);
				rent.add(r1); 
				
			}
			List<Rent> rent1=new ArrayList<>();
			for(Rent r2:rR.findAll()) {
				
				rent1.add(r2); 
				
			}
			
			
			session.setAttribute("rent", rent1);
			System.out.println("rentsum"+sum);
			
			session.setAttribute("sum",sum);
		
	       
		return "rentcheckout";
	}
	
	
	@RequestMapping("/checkout")
	public String checkout(HttpSession session)
	{

        int sum=0;
        int total=0;
        List<Cart> cart1=new ArrayList<>();
		for(Cart car:cR.findAll()) {
			System.out.println("pro price"+car.getPrice());
			sum=sum+(Integer.parseInt(car.getPrice())*car.getQuantity());
			
			System.out.println("sum"+sum);
			System.out.println("total"+total);
			cart1.add(car); 
			
		}
		System.out.println(total);
		System.out.println(sum);
		
		session.setAttribute("sum", sum);
		
		return "checkout";
		
	}	
	
	@RequestMapping("/rent-details")
	public String rentdetails(Product p,HttpSession session)
	{
		
		session.setAttribute("products", p);
		
		return "rent-details";
		
	}
	
	
	@RequestMapping("/adminhome")
	public String adminhome() {
		
		return "adminhome";
	}
	@RequestMapping("/adfertilizers")
	public String adfertilizers(Fertilizers f,HttpSession session) {
		
		List<Fertilizers> fertilizers=new ArrayList<>();
		for(Fertilizers fertilizer:fR.findAll()) {
			
			fertilizers.add(fertilizer); 
		}
		
		session.setAttribute("fertilizers",fertilizers);
		
		return "adfertilizers";
	}
	@RequestMapping("/adpesticides")
	public List<Pesticides> adpesticides(HttpSession session) {
		
		List<Pesticides> pest=new ArrayList<>();
		for(Pesticides p:pR.findAll()) {
			
			pest.add(p); 
		}
		
		session.setAttribute("pesticides",pest);
		return pest;
	}
	
	@RequestMapping("/adtonics")
	public String adtonic(Tonics t,HttpSession session) {
      
		List<Tonics> tonics=new ArrayList<>();
		for(Tonics tonic:tR.findAll()) {
			
			tonics.add(tonic); 
		}
		
		session.setAttribute("tonics",tonics);
		
		
		return "adtonics";
	}
	
	@RequestMapping("/adseedproducts")
	public String adseedproducts(HttpSession session) {
		
		List<SeedProducts> seeds=new ArrayList<>();
		for(SeedProducts seed:sR.findAll()) {
			
			seeds.add(seed); 
		}
		
		session.setAttribute("seedproducts",seeds);
		return "adseedproducts";
	}
	
	@RequestMapping("/adfarminstruments")
	public String adfarminstrument(HttpSession session) {
		
		List<Farminstruments> instr=new ArrayList<>();
		for(Farminstruments fr:iR.findAll()) {
			
			instr.add(fr); 
		}
		
		session.setAttribute("farminstruments",instr);
		
		return "adfarminstruments";
		
	}
	@RequestMapping("/adrentinstruments")
	public String adrentinstrument(HttpSession session) {
		
		List<Rentinstruments> rinstr=new ArrayList<>();
		for(Rentinstruments ri:riR.findAll()) {
			
			rinstr.add(ri); 
		}
		
		session.setAttribute("rentinstruments",rinstr);
		
		return "adrentinstruments";
		
	}

	
	@RequestMapping("/addpesticides")
	public String addpesticides(Pesticides p) {
		
	
		return "addpesticides";
	}
	
	@PostMapping("/addpesticides")
	public String pesticides(Pesticides p) {
		
		pR.save(p);
		
		return "redirect:/adpesticides";
	}
	
	
	@RequestMapping("/addfertilizers")
	public String addfertilizers() {
		return "addfertilizers";
	}
	@PostMapping("/addfertilizers")
	public String addfertilizers(Fertilizers f) {
		
		fR.save(f);
		return "addfertilizers";
	}

	@RequestMapping("/addfarminstruments")
	public String addfarminstruments() {
		return "addfarminstruments";
	}
	@PostMapping("/addfarminstruments")
	public String addfarminstruments(Farminstruments f) {
		
		iR.save(f);
		return "addfarminstruments";
	}
	

	@RequestMapping("/addrentinstruments")
	public String addrentinstruments() {
		return "addrentinstruments";
	}
	@PostMapping("/addrentinstruments")
	public String addrentinstruments(Rentinstruments r) {
		
		riR.save(r);
		return "addrentinstruments";
	}
	
	@RequestMapping("/addseedproducts")
	public String addseedproducts() {
		return "addseedproducts";
	}
	@PostMapping("/addseedproducts")
	public String addseedproducts(SeedProducts s) {
		
		sR.save(s);
		return "addseedproducts";
	}
	
	@RequestMapping("/addtonics")
	public String addtonics() {
		return "addtonics";
	}
	@PostMapping("/addtonics")
	public String addtonics(Tonics t) {
		
		tR.save(t);
		return "addtonics";
	}
	
	
	@RequestMapping("/rentcheckout")
	public String rentcheckout(HttpSession session)
	{
		
		List<Rent> rinstr=new ArrayList<>();
		for(Rent ri:rR.findAll()) {
			
			rinstr.add(ri); 
		}
		
		
		session.setAttribute("rent", rinstr);
		return "rentcheckout";
		
	}	
	
	
	@GetMapping("/updatepesticides")
	public String updatepesticides(Pesticides p, HttpSession session) {
		System.out.println("hello1");
		session.setAttribute("pesticides", p);
		return "updatepesticides";
	}

	@PostMapping("/updatepesticides")
	public String updatepesticide(Pesticides p, HttpSession session) {
		System.out.println("hello");
		Optional<Pesticides> optional = pR.findById(p.getPest_ID());
		Pesticides p1  = optional.get();
		p1.setProduct_name(p.getProduct_name());
		p1.setProduct_image(p.getProduct_image());
		p1.setProduct_price(p.getProduct_price());
		pR.save(p1);
		List<Pesticides> pest = new ArrayList<>();
		for (Pesticides pe : pR.findAll()) {

			pest.add(pe);
		}

		session.setAttribute("pesticides", pest);

		return "adpesticides";

	}
	@RequestMapping("/deletepesticides")
	public String deletepesticides(int id, HttpSession session) {
		pR.deleteById(id);
		List<Pesticides> pest = new ArrayList<>();
		for (Pesticides pe : pR.findAll()) {

			pest.add(pe);
		}

		session.setAttribute("pesticides", pest);

		return "adpesticides";
	}
	@GetMapping("/updaterentinstruments")
	public String update(Rentinstruments r, HttpSession session) {

		session.setAttribute("rentinstruments", r);
		return "updaterentinstruments";
	}

	@PostMapping("/updaterentinstruments")
	public String updaterentinstruments(Rentinstruments r, HttpSession session) {
		
		Optional<Rentinstruments> optional = riR.findById(r.getRent_Id());
		Rentinstruments r1  = optional.get();
		r1.setProduct_name(r.getProduct_name());
		r1.setProduct_image(r.getProduct_image());
		r1.setProduct_price(r.getProduct_price());
		riR.save(r1);
		List<Rentinstruments> rinstr = new ArrayList<>();
		for (Rentinstruments ri : riR.findAll()) {

			rinstr.add(ri);
		}

		session.setAttribute("rentinstruments", rinstr);

		return "adrentinstruments";

	}
	
	@RequestMapping("/deleterentinstruments")
	public String deleterentinstruments(int id, HttpSession session) {
		riR.deleteById(id);
		List<Rentinstruments> rinstr = new ArrayList<>();
		for (Rentinstruments ri : riR.findAll()) {

			rinstr.add(ri);
		}

		session.setAttribute("rentinstruments", rinstr);

		return "adrentinstruments";
		
		
	}
	
	@GetMapping("/updateseedproducts")
	public String updateseedproducts(SeedProducts s, HttpSession session) {

		session.setAttribute("seedproducts", s);
		return "updateseedproducts";
	}

	@PostMapping("/updateseedproducts")
	public String updateseedproduct(SeedProducts s, HttpSession session) {
		
		Optional<SeedProducts> optional = sR.findById(s.getSeed_products_ID());
		SeedProducts s1  = optional.get();
		s1.setProduct_name(s.getProduct_name());
		s1.setProduct_image(s.getProduct_image());
		s1.setProduct_price(s.getProduct_price());
		sR.save(s1);
		List<SeedProducts> seeds = new ArrayList<>();
		for (SeedProducts seed : sR.findAll()) {

			seeds.add(seed);
		}

		session.setAttribute("seedproducts", seeds);
		return "adseedproducts";

	}
	
	@RequestMapping("/deleteseedproducts")
	public String deleteseedproducts(int id, HttpSession session) {
		
		sR.deleteById(id);
		List<SeedProducts> seeds = new ArrayList<>();
		for (SeedProducts seed : sR.findAll()) {

			seeds.add(seed);
		}

		session.setAttribute("seedproducts", seeds);
		return "adseedproducts";
		
	}
	
	@GetMapping("/updatefarminginstruments")
	public String updatefarminginstruments(Farminstruments f, HttpSession session) {

		session.setAttribute("farminginstruments", f);
		return "updatefarminginstruments";
	}

	@PostMapping("/updatefarminginstruments")
	public String updatefarminginstrument(Farminstruments f, HttpSession session) {
		
		Optional<Farminstruments> optional = iR.findById(f.getInstru_Id());
		Farminstruments f1  = optional.get();
		f1.setProduct_name(f.getProduct_name());
		f1.setProduct_image(f.getProduct_image());
		f1.setProduct_price(f.getProduct_price());
		iR.save(f1);
		List<Farminstruments> instr = new ArrayList<>();
		for (Farminstruments fr : iR.findAll()) {

			instr.add(fr);
		}

		session.setAttribute("farminginstruments", instr);

		return "adfarminginstruments";

	}
	
	
	
	@RequestMapping("/deletefarminginstruments")
	public String deletefarminginstrument(int id, HttpSession session) {
		
		iR.deleteById(id);
		List<Farminstruments> instr = new ArrayList<>();
		for (Farminstruments fr : iR.findAll()) {

			instr.add(fr);
		}

		session.setAttribute("farminginstruments", instr);

		return "adfarminginstruments";
		
	}
	
	@GetMapping("/updatetonics")
	public String updatetonics(Tonics t, HttpSession session) {

		session.setAttribute("tonics", t);
		return "updatetonics";
	}

	@PostMapping("/updatetonics")
	public String updatetonic(Tonics t, HttpSession session) {
		System.out.println(t.getTonic_ID());
		Optional<Tonics> optional = tR.findById(t.getTonic_ID());
		Tonics t1 = optional.get();
		t1.setProduct_name(t.getProduct_name());
		t1.setProduct_image(t.getProduct_image());
		t1.setProduct_price(t.getProduct_price());
		tR.save(t1);
		List<Tonics> tonics = new ArrayList<>();
		for (Tonics tonic : tR.findAll()) {

			tonics.add(tonic);
		}

		session.setAttribute("tonics", tonics);

		return "adtonics";

	}

	@RequestMapping("/deletetonics")
	public String deletetetonics(int id, HttpSession session) {
		tR.deleteById(id);

		System.out.println("hello");
		List<Tonics> tonics = new ArrayList<>();
		for (Tonics tonic : tR.findAll()) {

			tonics.add(tonic);
		}

		session.setAttribute("tonics", tonics);

		return "adtonics";
	}
	
	@GetMapping("/updatefertilizers")
	public String updatefertilizers(Fertilizers f, HttpSession session) {

		session.setAttribute("fertilizers", f);
		return "updatefertilizers";
	}

	@PostMapping("/updatefertilizers")
    public String updatefertilizer(Fertilizers f,HttpSession session) {
 	      System.out.println(f.getFertilizer_ID());
 	     Optional<Fertilizers> optional=fR.findById(f.getFertilizer_ID());
 	     Fertilizers f1=optional.get();
 	     f1.setProduct_name(f.getProduct_name());
 	     f1.setProduct_image(f.getProduct_image());
 	     f1.setProduct_price(f.getProduct_price());
 	     fR.save(f1);
 	     List<Fertilizers> fertilizers =new ArrayList<>();
 			for(Fertilizers fertilizer:fR.findAll()) {
 				
 				fertilizers.add(fertilizer); 
 			}
 			
 			session.setAttribute("fertilizers",fertilizers);
 	    	
 	    	return "adfertilizers";
 	   
     	
     }
	
	@RequestMapping("/deletefertilizers")
	public String deleteferilizers(int id, HttpSession session) {
		fR.deleteById(id);
		 List<Fertilizers> fertilizers =new ArrayList<>();
			for(Fertilizers fertilizer:fR.findAll()) {
				
				fertilizers.add(fertilizer); 
			}
			
			session.setAttribute("fertilizers",fertilizers);
	    	
	    	return "adfertilizers";
	   
	}
	
	
	@RequestMapping("/finalorders")
	public String finalorders(FinalOrders f,HttpSession session) {
		List<FinalOrders> fin = new ArrayList<>();
		for (FinalOrders fo : foR.findAll()) {

			fin.add(fo);
		}

		session.setAttribute("orders", fin);
		
		return "finalorders";
	}
	
	@Autowired
	FinalOrdersRepository foR;
	

	@Autowired
	
	private JavaMailSender javaMailSender;
	
	@PostMapping("/finalorders")
	public String finalorderssave(FinalOrders f,Email em,HttpSession session) throws MessagingException {
		
		
		foR.save(f);
		System.out.println(f.getName());
		System.out.println(f.getPrice());
		 try {
			  MimeMessage messege=javaMailSender.createMimeMessage();
			  MimeMessageHelper helper=new MimeMessageHelper(messege);
			  helper.setFrom("carrentalmanagementcompany@gmail.com\r\n"
			  		+ "");
			  helper.setTo(f.getUseremail());
			  helper.setSubject("Your Order Confirmed!");
			  helper.setText("Dear [Customer],\r\n"
			  		+ "\r\n"
			  		+ "Exciting news! Your order has been successfully confirmed ! If you have any queries, feel free to reach out.\r\n"
			  		+ "\r\n"
			  		+ "Best regards,\r\n"
			  		+ "[Your Company Name]");
			 
			  System.out.println("email");
			  javaMailSender.send(messege);
			  
		  }catch(MailSendException e) {
			  System.out.println(e);
			  System.out.println("hi");
			  e.printStackTrace();
			  
		  }
		 	session.setAttribute("msg", "send");
			
			session.setAttribute("orders",f);
		 
		 	if(f.getPayments().equals("Credit Card")) {
		 		return "redirect:/credit";
		 	}else if(f.getPayments().equals("Cash On Delivery")) {
		 		return "redirect:/cash";
		 		
		 	}else if(f.getPayments().equals("UPI")){
		 		return "redirect:/upi";
		 	}else {
		 		return "redirect:/checkout";
		 	}
		 
		
		
	}
	
	@Autowired
	RentOrdersRepository roR;
	
	@RequestMapping("/rentorders")
	public String rentorders(RentOrders r,HttpSession session) {
		List<RentOrders> rin = new ArrayList<>();
		for (RentOrders ro : roR.findAll()) {

			rin.add(ro);
		}

		session.setAttribute("rentorders", rin);
		
		return "rentorders";
	}
	

	@PostMapping("/rentorders")
	public String rentorderssave(RentOrders r,Email em,HttpSession session) throws MessagingException {
		
		
		roR.save(r);
		 try {
			  MimeMessage messege=javaMailSender.createMimeMessage();
			  MimeMessageHelper helper=new MimeMessageHelper(messege);
			  helper.setFrom("carrentalmanagementcompany@gmail.com\r\n"
			  		+ "");
			  helper.setTo(r.getUseremail());
			  helper.setSubject("Your Order Confirmed!");
			  helper.setText("Dear [Customer],\r\n"
			  		+ "\r\n"
			  		+ "Exciting news! Your order has been successfully confirmed ! If you have any queries, feel free to reach out.\r\n"
			  		+ "\r\n"
			  		+ "Best regards,\r\n"
			  		+ "[Royal Agro Store]");
			 
			  System.out.println("email");
			  javaMailSender.send(messege);
			  
		  }catch(MailSendException e) {
			  System.out.println(e);
			  System.out.println("hi");
			  e.printStackTrace();
			  
		  }
		 
		 session.setAttribute("msg", "send");
			
		 session.setAttribute("rentorders",r);
		 
		 	if(r.getPayments().equals("Credit Card")) {
		 		return "redirect:/rentcredit";
		 	}else if(r.getPayments().equals("Cash On Delivery")) {
		 		return "redirect:/rentcash";
		 		
		 	}else if(r.getPayments().equals("UPI")){
		 		return "redirect:/upi";
		 	}else if(r.getPayments().equals(null)){
		 		return "redirect:/checkout";
		 	}else if(r.getPayments().equals(null)){
		 		return "redirect:/checkout";
		 	}else {
		 		return "redirect:/checkout";
		 	}
		 
		
		
		
	}
	
	
	@Autowired
	ClientRepository clR;

	@GetMapping("/testimonial")
	public String clients(com.example.demo.bean.Client client, HttpSession session) {

		List<com.example.demo.bean.Client> clients = new ArrayList<>();
		for (com.example.demo.bean.Client c : clR.findAll()) {

			clients.add(c);
		}

		session.setAttribute("clients", clients);

		return "testimonial";

	}

	@PostMapping("/testimonial")
	public String client(com.example.demo.bean.Client client, HttpSession session) {

		clR.save(client);
		List<com.example.demo.bean.Client> clients = new ArrayList<>();
		for (com.example.demo.bean.Client c : clR.findAll()) {

			clients.add(c);
		}

		session.setAttribute("clients", clients);

		return "testimonial";

	}
	
	@RequestMapping("/feedbacks")
	public String feedback(com.example.demo.bean.Client client, HttpSession session) {

		
		List<com.example.demo.bean.Client> clients = new ArrayList<>();
		for (com.example.demo.bean.Client c : clR.findAll()) {

			clients.add(c);
		}

		session.setAttribute("clients", clients);

		return "feedbacks";

	}
	
	@RequestMapping("/deletefeedback")
	public String deletefeedback(Client c,HttpSession session) {
		clR.deleteById(c.getId());
		 List<Client> client=new ArrayList<>();
			for(Client cl:clR.findAll()) {
				
				client.add(cl); 
			}
			
			session.setAttribute("clients",client);
	    
		return "feedbacks";
		
	}
	
	@RequestMapping("/credit")
	public String credit() {
		return "credit";
	}

	@RequestMapping("/upi")
	public String upi() {
		return "upi";
	}

	@RequestMapping("/cash")
	public String cash(FinalOrders f) {
		
		
		return "cash";
	}
	@RequestMapping("/rentcash")
	public String rentcash(RentOrders f) {
		
		
		return "rentcash";
	}

	
	

	@RequestMapping("/rentcredit")
	public String rentcredit(RentOrders f) {
		
		
		return "rentcredit";
	}
		
	}


	
	
	



