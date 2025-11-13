class Badge {
    public String print(Integer id, String name, String department) {
        String formatted="";
    
    	if(id != null) {
    		formatted = formatted.concat("[").concat(String.valueOf(id)).concat("] - ");
    	}
    	if(name != null) {
    		name = name.trim();
    		formatted = formatted.concat(name);
    	}
        	if(department == null) {
                department = "OWNER";
            }
            else{
                department = department.toUpperCase();
            }
    		
        formatted = formatted.concat(" - ").concat(department);
        return formatted;
    }
}
