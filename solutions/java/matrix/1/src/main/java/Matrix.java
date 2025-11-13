
class Matrix {
    private String matrixAsString;
    
    Matrix(String matrixAsString) {
          this.matrixAsString = matrixAsString;
    }
    

    int[] getRow(int rowNumber) {
    	String[] rows = this.matrixAsString.toString().split("\n");
    	
    	if(rowNumber < 1 || rowNumber > rows.length ) {
    		return null;
    	}
    	
    	String row = rows[rowNumber - 1];
    	
    	String[] digits = row.trim().split("\\s+");
    	
    	int[] digitRow = new int[digits.length];
    	
    	for(int x = 0; x < digits.length; x++) {
    		digitRow[x] = Integer.parseInt(digits[x]);
    	}
    	
    	return digitRow;
    }

    int[] getColumn(int columnNumber) {
    	String[] rows = this.matrixAsString.toString().split("\n");
    	String[] firstRow = rows[0].trim().split("\\s+");
    	if(columnNumber < 1 || columnNumber > firstRow.length ) {
    		return null;
    	}
    	int[] digitCol = new int[rows.length];
    	
    	for(int y = 0; y < rows.length; y++) {
    		String[] arrNumrow = rows[y].toString().trim().split("\\s+");	
    		for(int x = 0; x < arrNumrow.length; x++) {
    			if(x == columnNumber-1) {
    			   digitCol[y] = Integer.parseInt(arrNumrow[x]);
    			}
    		}
    		
    	}
    	return digitCol;
    	
    	
    }
}