class SqueakyClean {
    static String clean(String identifier) {
    	//identifier = identifier.replace(' ', '_');
    	
    	//kebab case
    	StringBuilder r = new StringBuilder();
    	boolean uppercaseNext = false;
    	
    	for(char c : identifier.toCharArray()) {
    		if(c == ' ') {
    			r.append('_');
    		}
    		else if (c == '-') {
    			uppercaseNext = true;
    		}
    		else {
    			if(uppercaseNext) {
    				r.append(Character.toUpperCase(c));
    				uppercaseNext = false;
    			}
    			else {
    				switch(c) {
    				case '0': r.append('o'); break;
    				case '1': r.append('l'); break;
    				case '3': r.append('e'); break;
    				case '4': r.append('a'); break;
    				case '7': r.append('t'); break;
    				}
    				
    				if(Character.isLetter(c) || c == '_')
    				{
    					r.append(c);
    				}
    			}
    		}
    	}
    	
    	return r.toString();
    }
}