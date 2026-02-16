package com.qa.opencart.Constants;

import java.util.List;

public class AppConstant {

   public static  final String LOGIN_PAGE_TITLE = "Account Login";
   public static final String HOME_PAGE_TITLE= "My Account";
   public static final String LOGIN_PAGE_FRACTION_URL ="route=account/login";
   public static final String HOME_PAGE_FRACTION_URL ="route=account/account";
   public static final int  DEFAULT_TIMEOUT= 5;
   public static final int  MEDIUM_DEFAULT_TIMEOUT= 10;
   public static final int  LONG_DEFAULT_TIMEOUT= 15;
   public static  List<String> EXPECTED_ACCOUNT_PAGE_HEADER= List.of("My Account","My Orders","My Affilate Account","Newsletter");
   public static final String REGISTERATION_SUCCESS_MESSAGE ="Your Account Has Been Created";





}