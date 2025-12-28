…………………..TCP…………………
Input/OutputStream:
DÃY CON LIÊN TIẾP TĂNG DÀI NHẤT
[Mã câu hỏi (qCode): RnPqP3f7].
Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a.        Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;76B68B3B".
b.   Nhận dữ liệu từ server là một chuỗi các giá trị số nguyên được phân tách bởi ký tự ",". Ví dụ: 5,10,20,25,50,40,30,35.
c.   Tìm chuỗi con tăng dần dài nhất và gửi độ dài của chuỗi đó lên server. Ví dụ: 5,10,20,25 có độ dài 4.
d.   Đóng kết nối và kết thúc chương trình.
Bài làm:
package TCP;
import java.io.*;
import java.net.*;
import java.util.*;
public class DayConTangDaiNhat {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        String code = "B21DCCN001;XGIm2Fc7";
        out.write(code.getBytes());
        out.flush();
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        ArrayList<Integer>a = new ArrayList<>();
        String []tmp = s.trim().split(",");
        for(String x: tmp) a.add(Integer.parseInt(x));
        int n = a.size();
        int []f= new int[n], trace = new int[n]; Arrays.fill(trace, -1);
        for(int i = 0;i<n;i++) f[i] = 1;
        for(int i=0;i<n;i++){
            for(int j = 0;j<i;j++){
		if(a.get(j) < a.get(i) && f[i] < f[j] + 1){
                    f[i] = Integer.max(f[i],f[j]+1);
                    trace[i] = j;
                }
            }
	}
        int maxLength = 0;
        int endIndex = 0;
        for (int i = 0; i < n; i++) {
            if (f[i] > maxLength) {
                maxLength = f[i];
                endIndex = i;
            }
        }
        // Khôi phục dãy con LIS
        ArrayList<Integer> lis = new ArrayList<>();
        while (endIndex != -1) {
            lis.add(0, a.get(endIndex));
            endIndex = trace[endIndex];
        }
        String ans = String.format("%d", lis.get(0));
        for(int i = 1;i<lis.size();i++) ans+=String.format(",%d", lis.get(i));
        ans+=String.format(";%d", lis.size());
        System.out.println(ans);
        out.write(ans.getBytes()); out.flush();
        in.close(); out.close(); socket.close();
    }
}
TỔNG GẤP ĐÔI TRUNG BÌNH
[Mã câu hỏi (qCode): TL9Pol9D].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B16DCCN999;D45EFA12"
b. Nhận dữ liệu từ server là một chuỗi các số nguyên được phân tách bởi ký tự ",".
Ví dụ: "10,5,15,20,25,30,35"
c. Xác định hai số trong dãy có tổng gần nhất với gấp đôi giá trị trung bình của toàn bộ dãy. Gửi thông điệp lên server theo định dạng "num1,num2".
Ví dụ: Với dãy "10,5,15,20,25,30,35", gấp đôi giá trị trung bình là 40, hai số có tổng gần nhất là 15 và 25. Gửi lên server chuỗi "15,25".
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class Tong_x2_TB{
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        //MSV mã đề
        String code = "B21DCCN169;TL9Pol9D";
        out.write(code.getBytes());
        out.flush();
        //Đọc xâu
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        //Chuyển xâu thành dãy số
        ArrayList<Integer>a = new ArrayList<>();
        String []a1 = s.trim().split(",");
        for(String x: a1) a.add(Integer.parseInt(x));
        Collections.sort(a);
        //Xử lí
        ///Tính TBC
        int tong = 0, n = a.size();
        for(int i = 0;i<n;i++) tong+=a.get(i);
        float tbc = (float)tong/n;
        ///Khởi trị 2 số và khoảng cách
        float kcach = Float.MAX_VALUE, mucTieu = 2 * tbc;//Khoảng cách giữa cụm tổng 2 số với tbc
        int so1 = 0, so2 = 0;
        //Tìm số gần TB nhất
        for(int i = 0;i<n;i++){
            for(int j = i + 1;j<n;j++){
                int sum = a.get(i) + a.get(j);
                float hieu = Math.abs(sum - mucTieu);
                if (hieu < kcach) {
                    kcach = hieu;
                    so1 = a.get(i);
                    so2 = a.get(j);
                }
            }
        }
        String ans = String.format("%d,%d", so1, so2);
        System.out.println(ans);
        out.write(ans.getBytes());
        out.flush();
        in.close();
        out.close();
        socket.close();
    }
}
TỔNG CÁC SỐ NGUYÊN TỐ
[Mã câu hỏi (qCode): ZRFRsEcM].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B16DCCN999;C89DAB45"
b. Nhận dữ liệu từ server là một chuỗi các số nguyên được phân tách bởi ký tự ",".
Ví dụ: "8,4,2,10,5,6,1,3"
c. Tính tổng của tất cả các số nguyên tố trong chuỗi và gửi kết quả lên server.
Ví dụ: Với dãy "8,4,2,10,5,6,1,3", các số nguyên tố là 2, 5, 3, tổng là 10. Gửi lên server chuỗi "10".
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class TongCacSNT{
    public static int check(int n){
        if(n<=1) return 0;
        for(int i = 2;i<=(int)Math.sqrt(n);i++){
            if(n%i==0) return 0;
        }
        return 1;
    }
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        //MSV mã đề
        String code = "B21DCCN377;htKatHFO";
        out.write(code.getBytes());
        out.flush();
        //Đọc xâu
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        //Chuyển xâu thành dãy số
        ArrayList<Integer>a = new ArrayList<>();
        String []a1 = s.trim().split(",");
        for(String x: a1) a.add(Integer.parseInt(x));
        //Xử lí
        int tong = 0;
        for(int x: a){
            if(check(x)==1)tong+=x;
        }
        String ans = String.format("%d", tong);
        System.out.println(ans);
        out.write(ans.getBytes());
        out.flush();
        in.close();
        out.close();
        socket.close();
    }
}
VỊ TRÍ CÂN BẰNG TỔNG
[Mã câu hỏi (qCode): zmNHK0Y7].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B16DCCN999;E56FAB67"
b. Nhận dữ liệu từ server là một chuỗi các số nguyên được phân tách bởi ký tự ",".
Ví dụ: " 3,7,2,5,8,1"
c. Tìm vị trí mà độ lệch của tổng bên trái và tổng bên phải là nhỏ nhất -> Gửi lên server vị trí đó, tổng trái, tổng phải và độ lệch. Ví dụ: với dãy " 3,7,2,5,8,1", vị trí 3 có độ lệch nhỏ nhất = 3 → Kết quả gửi server: "3,12,9,3"
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class ViTriCanBang{
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        //MSV mã đề
        String code = "B21DCCN169;zmNHK0Y7";
        out.write(code.getBytes());
        out.flush();
        //Đọc xâu
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        //Chuyển xâu thành dãy số
        ArrayList<Integer>a = new ArrayList<>();
        String []a1 = s.trim().split(",");
        for(String x: a1) a.add(Integer.parseInt(x));
        //Xử lí
        ///Xét từng vị trí rồi tính độ lệch giữa mảng trái và mảng phải
        int n = a.size(), pos = 0, res = Integer.MAX_VALUE, tongTrai = 0, tongPhai = 0;
        for(int i = 1;i<n - 1;i++){
            int tong1 = 0, tong2 = 0;
            for (int j = 0; j < i; j++) tong1 += a.get(j);
            for (int j = i + 1; j < n; j++) tong2 += a.get(j);
            int hieu = Math.abs(tong1 - tong2);
            if (hieu < res) {
                res = hieu;
                pos = i;
                tongTrai = tong1;
                tongPhai = tong2;
            }
        }
        String ans = String.format("%d,%d,%d,%d", pos, tongTrai, tongPhai, res);
        System.out.println(ans);
        out.write(ans.getBytes());
        out.flush();
        in.close();
        out.close();
        socket.close();
    }
}

DÃY CON LIÊN TIẾP KHÔNG LẶP DÀI NHẤT
[Mã câu hỏi (qCode): HyHAk4P5].
Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2206 (thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client thực hiện kết nối tới server sử dụng các luồng byte (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a.        Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;10048F28".
b.   Nhận chuỗi ký tự s từ server. Ví dụ: "abcabcbb"
c.   Tìm và gửi lên server chuỗi con dài nhất từ chuỗi nhận được mà không có ký tự lặp lại theo format "longestsubstring;length". Ví dụ: "abc;3".
d.   Đóng kết nối và kết thúc chương trình.
Bài làm:
package TCP;
import java.io.*;
import java.net.*;
import java.util.*;
public class DayConKhongLapDaiNhat {
    public static void main(String[] args) throws Exception{
        //
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        //
        String code = "B21DCCN214;HyHAk4P5";
        out.write(code.getBytes());
        out.flush();
        //
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        //
        int ans = 0;//độ dài xâu con dài nhất không lặp
        String strMax = "";//dãy con dài nhất không lặp
        String res = "";
        for(int i = 0;i<s.length();i++){
            int []cnt = new int[256];
            String tmp = "";
            for(int j = i;j<s.length();j++){
                if(cnt[s.charAt(j)]==1) break;
                else{
                    cnt[s.charAt(j)]=1;
                    tmp+=s.charAt(j);
                    if(tmp.length() > strMax.length()){ 
                        strMax = tmp;
                        ans = tmp.length();
                    }
                }
            }
        }
        res = String.format("%s;%d", strMax, ans);
        System.out.println(res);
        //
        out.write(res.getBytes());
        out.flush();
    }
}
DÃY SỐ COLLAZT
[Mã câu hỏi (qCode): BDF0CKv5].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2206 (thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s).
Yêu cầu là xây dựng một chương trình client tương tác tới server ở trên sử dụng các luồng byte (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;2B3A6510"
b. Nhận dữ liệu từ server là một số nguyên n nhỏ hơn 400. Ví dụ: 7
c. Thực hiện các bước sau đây để sinh ra chuỗi từ số nguyên n ban đầu và gửi lên server.
Gọi n là số hiện tại, n1 là số tiếp theo. Ta có:
·       Nếu n là số chẵn à n1 = n / 2;
·       Nếu n là số lẻ à n1 = 3n + 1
Lặp lại quá trình trên cho đến khi n = 1, tại đó dừng thuật toán.
Kết quả là một dãy số liên tiếp, bắt đầu từ n ban đầu, kết thúc tại 1 và độ dài của chuỗi theo format "chuỗi kết quả; độ dài"  Ví dụ: kết quả với n = 7 thì dãy: 7 22 11 34 17 52 26 13 40 20 10 5 16 8 4 2 1; 17
d.   	Đóng kết nối và kết thúc chương trình.
Bài làm:
package B22DCCN007;
import java.io.*;
import java.net.*;
import java.util.*;
public class DaySoCollazt{
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();
        //Gửi mã sinh viên, mã đề
        String code = "B22DCCN007;BDF0CKv5";
        out.write(code.getBytes());
        out.flush();
        //Đọc luồng byte
        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead);
        System.out.println(s);
        //Nhận số n
        int n = Integer.parseInt(s);
        ArrayList<Integer>ans = new ArrayList<>();
        while (n != 1){
            ans.add(n);
            if (n % 2 == 1) n = 3 * n + 1;
            else n /= 2;
        }
        ans.add(1);
        int S = ans.size();
        String res = "";
        for(int i = 0; i < S - 1; i++) res += String.format("%d ", ans.get(i));
        res += String.format("%d; %d", ans.get(S - 1), S);
        System.out.println(res);
        out.write(res.getBytes()); out.flush();
        //Đóng kết nối
        in.close(); out.close(); socket.close();
    }
}

DataSteam:
MÃ HOÁ CAESAR
[Mã câu hỏi (qCode): doW5fnkq]. Mật mã caesar, còn gọi là mật mã dịch chuyển, để giải mã thì mỗi ký tự nhận được sẽ được thay thế bằng một ký tự cách nó một đoạn s. Ví dụ: với s = 3 thì ký tự “A” sẽ được thay thế bằng ký tự “D”.
Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2207 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng chương trình client tương tác với server trên, sử dụng các luồng byte (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:
b.  Nhận lần lượt chuỗi đã bị mã hóa caesar và giá trị dịch chuyển s nguyên
Bài làm:
import java.io.*;
import java.net.*;
import java.util.*;
public class MaHoaCaesar {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B22DCCN146;doW5fnkq";
        out.writeUTF(code);
        out.flush();
        String s = in.readUTF(); int k = in.readInt();
        System.out.println(s + " " + k);
        String ans = "";
        for(char x: s.toCharArray()){
            if (Character.isLetter(x)) {
                char base = Character.isUpperCase(x) ? 'A' : 'a';
                x = (char) (((x - base - k + 26) % 26) + base);
            }
            ans+=x;
        }
        System.out.println(ans);
        out.writeUTF(ans);
        out.flush();
    }
}
ĐỔI CHIỀU VÀ BIẾN THIÊN
[Mã câu hỏi (qCode): oNGj55wV].  Một chương trình server cho phép kết nối qua TCP tại cổng 807 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu xây dựng chương trình client thực hiện giao tiếp với server sử dụng luồng data (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B10DCCN002;B4C5D6E7"
b. Nhận chuỗi chứa mảng số nguyên từ server, các phần tử được phân tách bởi dấu phẩy ",". Ví dụ: "1,3,2,5,4,
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class DoiChieuBienThien {
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B21DCCN169;oNGj55wV";
        out.writeUTF(code);
        out.flush();
        //Nhận dãy số
        String s = in.readUTF(); System.out.println(s);
        //Chuyển chuỗi thành dãy số
        ArrayList<Integer>a = new ArrayList<>();
        String []tmp = s.trim().split(",");
        for(String x: tmp) a.add(Integer.parseInt(x.trim()));
        //Chuyển vào dãy kết quả
        int bienThien = 0, n = a.size();
        for(int i = 0;i< n - 1;i++) bienThien+=Math.abs(a.get(i) - a.get(i + 1));
        int doiChieu = 0;
        for (int i = 1; i < n - 1; i++) {
            if ((a.get(i) > a.get(i - 1) && a.get(i) > a.get(i + 1)) ||(a.get(i) < a.get(i - 1) && a.get(i) < a.get(i + 1)))  doiChieu++;
        }
        out.writeInt(doiChieu); System.out.println(doiChieu);
        out.writeInt(bienThien); System.out.println(bienThien);
        in.close(); out.close(); socket.close();
    }
}
ĐẢO NGƯỢC ĐOẠN DÀI K
[Mã câu hỏi (qCode): dCNDHojG].  Một chương trình server cho phép kết nối qua TCP tại cổng 2207 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu xây dựng chương trình client thực hiện giao tiếp với server sử dụng luồng data (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B10DCCN003;C6D7E8F9"
b. Nhận lần lượt:
•     	Một số nguyên k là độ dài đoạn.
•     	Chuỗi chứa mảng số nguyên, các phần tử được phân tách bởi dấu phẩy ",".
Ví dụ: Nhận k = 3 và "1,2,3,4,5,6,7,8".
c. Thực hiện chia mảng thành các đoạn có độ dài k và đảo ngược mỗi đoạn, sau đó gửi mảng đã xử lý lên server. Ví dụ: Với k = 3 và mảng "1,2,3,4,5,6,7,8", kết quả là "3,2,1,6,5,4,8,7". Gửi chuỗi kết quả "3,2,1,6,5,4,8,7" lên server.
d. Đóng kết nối và kết thúc chương trình
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class DaoNguocDoanDaiK {
    public static void main(String[] args) throws IOException{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B21DCCN169;dCNDHojG";
        out.writeUTF(code);
        out.flush();
        //Nhận k và dãy số
        int k = in.readInt(); System.out.println(k);
        String s = in.readUTF(); System.out.println(s);
        //Chuyển chuỗi thành dãy số
        ArrayList<Integer>a = new ArrayList<>();
        String []tmp = s.trim().split(",");
        for(String x: tmp) a.add(Integer.parseInt(x.trim()));
        //Chuyển vào dãy kết quả
        ArrayList<Integer>res = new ArrayList<>();
        int n = a.size();
        for(int i = 0;i<n;i+=k){
            int j = Math.min(i + k - 1, n - 1);
            for(int o = j; o >= i; o--) res.add(a.get(o)); //Đưa từng đoạn đảo ngược
        }
        String ans = "";
        for(int i = 0;i<n;i++){
            ans+=String.format("%d", res.get(i));
            if(i!=n-1) ans+=",";
        }
        System.out.println(ans);
        out.writeUTF(ans);
        out.flush();
        in.close();
        out.close();
        socket.close();
    }
}
HỆ CƠ SỐ 8 VÀ 16
[Mã câu hỏi (qCode): 0LTGyX4p].  Một chương trình server cho phép kết nối qua TCP tại cổng 2207 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu xây dựng chương trình client thực hiện giao tiếp với server sử dụng luồng data (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:
a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
Ví dụ: "B10DCCN001;A1B2C3D4"
b. Nhận một số nguyên hệ thập phân từ server. Ví dụ: 255
c. Chuyển đổi số nguyên nhận được sang hai hệ cơ số 8 và 16. Gửi lần lượt chuỗi kết quả lên server. Ví dụ: Với số 255 hệ thập phân, kết quả gửi lên sẽ là một chuỗi dạng “377;FF”
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B21DCCN377_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class HeCoSo8 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B21DCCN377;0LTGyX4p";
        out.writeUTF(code);
        out.flush();
        int n = in.readInt(); System.out.println(n);
        String oct = Integer.toOctalString(n), hex = Integer.toHexString(n).toUpperCase();
        out.writeUTF(oct + ";" + hex); out.flush();
        in.close();out.close();socket.close();
    }
}
HỆ CƠ SỐ 2 VÀ 16
[Mã câu hỏi (qCode): UsLuWWET].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2207 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu sinh viên xây dựng chương trình client để tương tác với server, sử dụng các luồng data (DataInputStream và DataOutputStream) để trao đổi thông tin theo thứ tự sau:
a. Gửi mã sinh viên và mã câu hỏi: Chuỗi gồm mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;D68C93F7".
b. Nhận một số nguyên hệ thập phân từ server. Ví dụ:: 15226.
c. Chuyển đổi số nguyên nhận được sang hệ nhị phân và thập lục phân, ghép thành chuỗi và gửi lên server. Ví dụ: 15226 sẽ thành "11101101111010;3B7A"
d. Đóng kết nối: Kết thúc chương trình sau khi gửi kết quả chuyển đổi.
Bài làm:
package B22DCCN008;
import java.io.*;
import java.net.*;
import java.util.*;
public class HeCoSo2Va16 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B22DCCN008;UsLuWWET ";
        out.writeUTF(code);
        out.flush();
        int n = in.readInt(); System.out.println(n);
        String bin = Integer.toBinaryString(n), hex = Integer.toHexString(n).toUpperCase();
        out.writeUTF(bin + ";" + hex); out.flush();
        in.close();out.close();socket.close();
    }
}

HỆ CƠ SỐ 2
[Mã câu hỏi (qCode): hNO8EoAz].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2207 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu sinh viên xây dựng chương trình client để tương tác với server, sử dụng các luồng data (DataInputStream và DataOutputStream) để trao đổi thông tin theo thứ tự sau:
a. Gửi mã sinh viên và mã câu hỏi: Chuỗi gồm mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;D68C93F7".
b. Nhận một số nguyên hệ thập phân từ server. Ví dụ: 45
c. Chuyển đổi số nguyên nhận được sang hệ nhị phân và gửi chuỗi kết quả này lại cho server. Ví dụ: 45 sẽ thành chuỗi "101101"
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B22DCCN017;
import java.io.*;
import java.net.*;
import java.util.*;
public class HeCoSo2 {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        String code = "B22DCCN017;hNO8EoAz";
        out.writeUTF(code);
        out.flush();
        int n = in.readInt(); System.out.println(n);
        String bin = Integer.toBinaryString(n);
        out.writeUTF(bin); out.flush();
        in.close();out.close();socket.close();
    }
}
/*
BÀI 1. ĐỔI CHIỀU VÀ BIẾN THIÊN [Mã câu hỏi (qCode): oNGj55wV]. Một chương trình server cho phép kết nối qua TCP tại cổng 807 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu xây dựng chương trình client thực hiện giao tiếp với server sử dụng luồng data (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự:

a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B10DCCN002;B4C5D6E7"

b. Nhận chuỗi chứa mảng số nguyên từ server, các phần tử được phân tách bởi dấu phẩy ",". Ví dụ: "1,3,2,5,4,7,6" 

c. Tính số lần đổi chiều và tổng độ biến thiên trong dãy số. 


Đổi chiều: Khi dãy chuyển từ tăng sang giảm hoặc từ giảm sang tăng. 


Độ biến thiên: Tổng giá trị tuyệt đối của các hiệu số liên tiếp. 

Gửi lần lượt lên server: số nguyên đại diện cho số lần đổi chiều, sau đó là số nguyên đại diện cho tổng độ biến thiên. Ví dụ: Với mảng "1,3,2,5,4,7,6", số lần đổi chiều: 5 lần, Tổng độ biến thiên 11 -> Gửi lần lượt số nguyên 5 và 11 lên server. 


d. Đóng kết nối và kết thúc chương trình.
 */
package DataStream_use_DataInputStream
public class DoiChieuBienThien {

    public static void main(String[] args) {
        // Giả lập dữ liệu nhận từ Server
        String inputFromServer = "1,3,2,5,4,7,6";
        
        // Gọi hàm xử lý
        processLogic(inputFromServer);
    }

    public static void processLogic(String data) {
        // --- BƯỚC 1: Parse dữ liệu đầu vào ---
        String[] tokens = data.trim().split(",");
        int[] arr = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            arr[i] = Integer.parseInt(tokens[i].trim());
        }
        int totalVariation = 0; // Tổng độ biến thiên
        int changeCount = 0;    // Số lần đổi chiều
        int lastTrend = 0; 
        for (int i = 1; i < arr.length; i++) {
            int diff = arr[i] - arr[i-1];
            totalVariation += Math.abs(diff);
            int currentTrend = 0;
            if (diff > 0) currentTrend = 1;       // Đang tăng
            else if (diff < 0) currentTrend = -1; // Đang giảm
            if (currentTrend != 0) {
                if (lastTrend != 0 && currentTrend != lastTrend) {
                    changeCount++;
                }
                lastTrend = currentTrend;
            }
        }
    }
}

BufferedReader/BufferedWriter
HIỆU CỦA HAI TẬP KÝ TỰ
[Mã câu hỏi (qCode): wWTzyRuY]. [Loại bỏ các ký tự trong chuỗi thứ nhất mà xuất hiện trong chuỗi thứ hai] Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) theo kịch bản sau:
c.Loại bỏ các ký tự trong chuỗi thứ nhất mà xuất hiện trong chuỗi thứ hai, yêu cầu giữ nguyên thứ tự xuất hiện của ký tự. Gửi chuỗi thứ nhất đã được xử lý lên server.



LỌC KÝ TỰ
[Mã câu hỏi (qCode): mhUhFT2v]. [Loại bỏ ký tự đặc biệt, trùng và giữ nguyên thứ tự xuất hiện] Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác tới server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) theo kịch bản dưới đây:
a.                       Gửi một chuỗi gồm mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;7D6265E3"
b.                      Nhận một chuỗi ngẫu nhiên từ server
c.                       Loại bỏ ký tự đặc biệt, số, ký tự trùng và giữ nguyên thứ tự xuất hiện của ký tự. Gửi chuỗi đã được xử lý lên server.
d.                      Đóng kết nối và kết thúc chương trình
Bài làm:
package TCP;
import java.io.*;
import java.net.*;
import java.util.*;
public class LocKyTu {
    public static void main(String[] args) throws Exception{
        //Conn
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        //Gửi
        String code = "B21DCCN319;TuTa8p7";
        bw.write(code); bw.newLine(); bw.flush();
        //Nhận
        String s = br.readLine();
        System.out.println(s);
        //Xử lý
        int []cnt = new int[10005];
        for(char x: s.toCharArray()){ 
            if(Character.isAlphabetic(x)) cnt[x]++;
        }
        String ans = "";
        for(char x: s.toCharArray()){ 
            if(cnt[x] > 0){
                ans+=x;
                cnt[x] = 0;
            }
        }
        System.out.println(ans);
        //Gửi
        bw.write(ans); bw.newLine(); bw.flush();
    }
}
SẮP XẾP THEO ĐỘ DÀI
[Mã câu hỏi (qCode): we3kcWxZ].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) theo kịch bản sau:
a. Gửi một chuỗi chứa mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;C1234567"
b. Nhận từ server một chuỗi chứa nhiều từ, các từ được phân tách bởi khoảng trắng. Ví dụ: "hello world this is a test example"
c. Sắp xếp các từ trong chuỗi theo độ dài, thứ tự xuất hiện. Gửi danh sách các từ theo từng nhóm về server theo định dạng: "a, is, this, test, hello, world, example".
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class SapXepTheoDoDai {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        String code = "B21DCCN169;we3kcWxZ";
        bw.write(code); bw.newLine(); bw.flush();
        //Nhận xâu
        String s = br.readLine(); System.out.println(s);
        String []tmp = s.trim().split("\\s+");
        ArrayList<String>a = new ArrayList<>();
        for(String x: tmp) a.add(x);
        int n = a.size();
        Collections.sort(a, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.length() - s2.length();
            }
        });
        String ans = "";
        for(int i = 0;i<n - 1;i++) ans+=a.get(i) + ", ";
        ans+=a.get(n - 1);
        System.out.println(ans);
        bw.write(ans); bw.newLine(); bw.flush();
    }
}
. NÉN RLE
[Mã câu hỏi (qCode): ji3fQD3Q].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) theo kịch bản sau:
a. Gửi một chuỗi chứa mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode".
Ví dụ: "B15DCCN999;1D08FX21"
b. Nhận từ server một chuỗi chứa nhiều từ, các từ được phân tách bởi khoảng trắng.
Ví dụ: "hello world programming is fun"
c. Thực hiện đảo ngược từ và mã hóa RLE để nén chuỗi ("aabb" nén thành "a2b2"). Gửi chuỗi đã được xử lý lên server. Ví dụ: "ol2eh dlrow gnim2argorp si nuf".
d. Đóng kết nối và kết thúc chương trình
Bài làm:
package B21DCCN169_HE;
import java.io.*;
import java.net.*;
import java.util.*;
public class NenRLE {
    public static String xauDao(String s){
        String res = "";
        for(int i = s.length() - 1;i>=0;i--) res+=String.format("%c", s.charAt(i));
        return res;
    }
    public static String RLE(String s){
        int cnt = 1;
        String ans = "";
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1))cnt++;
            else {
                ans+=String.format("%c", s.charAt(i - 1));
                if(cnt >=2) ans+= String.format("%d", cnt);
                cnt = 1;
            }
        }
        ans+=String.format("%c", s.charAt(s.length() - 1));
        if(cnt >=2) ans+= String.format("%d", cnt);
        return ans;
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        String code = "B21DCCN169;ji3fQD3Q";
        bw.write(code); bw.newLine(); bw.flush();
        //Nhận xâu
        String s = br.readLine(); System.out.println(s);
        String []tmp = s.trim().split("\\s+");
        ArrayList<String>a = new ArrayList<>();
         // Đảo ngược từng từ rồi nén RLE
        for (String word : tmp) {
            String dao = xauDao(word);
            String nen = RLE(dao);
            a.add(nen);
        }
        // Ghép lại thành chuỗi kết quả
        String res = String.join(" ", a);
        System.out.println(res);
        bw.write(res); bw.newLine(); bw.flush();
        br.close();
        bw.close();
        socket.close();
    }

}
//[Mã câu hỏi (qCode): tbiyHOzY].  [Loại bỏ ký tự đặc biệt, trùng và giữ nguyên thứ tự xuất hiện] Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác tới server sử dụng các luồng ký tự (BufferedReader/BufferedWriter) theo kịch bản dưới đây:
//a.	Gửi một chuỗi gồm mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;7D6265E3"
//b.	Nhận một chuỗi ngẫu nhiên từ server
//c.	Loại bỏ ký tự đặc biệt, số, ký tự trùng và giữ nguyên thứ tự xuất hiện của ký tự. Gửi chuỗi đã được xử lý lên server.
//d.	Đóng kết nối và kết thúc chương trình
package CharacterStream_use_Bufferd;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

/**
 *
 * @author hoang
 */
public class LoaiBoKyTuTrungvaSovaDacBiet {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109",2208 );
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        String request = "B22DCCN019;tbiyHOzY";
        out.write(request);
        out.newLine();
        out.flush();
        
        String a= in.readLine();
        System.out.println(a);
        
        String kq ="";
        int [] cnt = new int[256];
        for(int i = 0 ; i < a.length(); i++){
            char c = a.charAt(i);
            cnt[c] ++;
        }
        for(int i = 0 ; i < a.length(); i++){
            char c = a.charAt(i);
            if(Character.isLetter(c) && cnt[c] > 0){
                kq += c;
                cnt[c] = 0;
            }
        }
        out.write(kq);
        out.newLine();
        out.flush();
    }
}
//[Mã câu hỏi (qCode): bsUEW3hb].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng byte (BufferedWriter/BufferedReader) theo kịch bản sau: 
//a.	Gửi một chuỗi gồm mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;BAA62945"
//b.	Nhận một chuỗi ngẫu nhiên từ server
//Ví dụ: dgUOo ch2k22ldsOo
//c.	Liệt kê các ký tự (là chữ hoặc số) xuất hiện nhiều hơn một lần trong chuỗi và số lần xuất hiện của chúng và gửi lên server
//Ví dụ: d:2,O:2,o:2,2:3,
//d.	Đóng kết nối và kết thúc chương trình.
package CharacterStream_use_Bufferd;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class DemTanSuatKyTu {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2208);
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        String request = "B22DCCN008;bsUEW3hb";
        out.write(request);
        out.newLine();
        out.flush();
        
        String a = in.readLine().trim().replace(" ", "");
        System.out.println(a);
        
        int [] cnt = new int [256];
        String kq ="";
        for(int i = 0 ; i < a.length(); i++){
            char c = a.charAt(i);
            cnt[c] ++;
        }
        for(int i = 0 ; i < a.length(); i++){
            char c =a.charAt(i);
            if(cnt[c] > 1 ){
                kq+= (c +":" +cnt[c] +",");
                cnt[c] = 0 ;
            }
        }
        out.write(kq);
        out.newLine();
        out.flush();
        
        in.close(); out.close();socket.close();
    }
}
/*
 [Mã câu hỏi (qCode): uTXGgAQS].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2208 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng byte (BufferedWriter/BufferedReader) theo kịch bản sau: 
a.	Gửi một chuỗi gồm mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;EC4F899B"
b.	Nhận một chuỗi ngẫu nhiên là danh sách các một số tên miền từ server
Ví dụ: giHgWHwkLf0Rd0.io, I7jpjuRw13D.io, wXf6GP3KP.vn, MdpIzhxDVtTFTF.edu, TUHuMfn25chmw.vn, HHjE9.com, 4hJld2m2yiweto.vn, y2L4SQwH.vn, s2aUrZGdzS.com, 4hXfJe9giAA.edu
c.	Tìm kiếm các tên miền .edu và gửi lên server
Ví dụ: MdpIzhxDVtTFTF.edu, 4hXfJe9giAA.edu
d.	Đóng kết nối và kết thúc chương trình.
 */
package CharacterStream_use_Bufferd;
import java.net.*;
import java.util.*;
import java.io.*;
public class TimChuoiCoDuoiEdu {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109",2208);
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        String request = "B22DCCN104;uTXGgAQS";
        out.write(request);
        out.newLine();
        out.flush();
        
        String a = in.readLine();
        System.out.println(a);
        String [] part = a.split(",");
        String kq = "";
        for(String b : part ){
            // dung contains cung dc nma nen dung endwith
            if(b.endsWith(".edu")){
                kq += b.trim() +", ";
            }
            
        }
        System.out.println(kq);
        kq = kq.substring(0,kq.length()-2).trim();
        out.write(kq);
        out.newLine();
        out.flush();
        
        
    }
}


OBJECT:
SẢN PHẨM
[Mã câu hỏi (qCode): PoFyczA9]. Thông tin sản phẩm vì một lý do nào đó đã bị sửa đổi thành không đúng, cụ thể:
a)  Tên sản phẩm bị đổi ngược từ đầu tiên và từ cuối cùng, ví dụ: “lenovo thinkpad T520” bị chuyển thành “T520 thinkpad lenovo”
b)   Số lượng sản phẩm cũng bị đảo ngược giá trị, ví dụ từ 9981 thành 1899
Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectInputStream / ObjectOutputStream) để gửi/nhận và sửa các thông tin bị sai của sản phẩm. Chi tiết dưới đây:
a)   Đối tượng trao đổi là thể hiện của lớp Product917 được mô tả như sau
•          Tên đầy đủ của lớp: TCP.Product917
•          Các thuộc tính: id int, code String, name String, quantity int
•          Hàm khởi tạo đầy đủ các thuộc tính được liệt kê ở trên
•          Trường dữ liệu: private static final long serialVersionUID = 917;
b)                     Tương tác với server theo kịch bản
1)                     Gửi đối tượng là chuỗi chứa mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;5AD2B818"
2)                     Receive một đối tượng là thể hiện của lớp Product917 từ server
3)                     Sửa các thông tin sai của sản phẩm về tên và số lượng. Gửi đối tượng vừa được sửa sai lên server
4)                     Đóng socket và kết thúc chương trình
Bài làm:
package TCP;
import java.io.*;
import java.net.*;
import TCP.Laptop;
public class SanPham {
    public static void main(String[] args) throws IOException, ClassNotFoundException{
        Socket socket = new Socket("203.162.10.109", 2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        //a.
        String code = "B21DCCN319;W7S23nSu";
        out.writeObject(code);
        out.flush();
        //b.
        Laptop product = (Laptop) in.readObject();
        System.out.println("San pham ban dau: " + product);
        //c.
        String name = product.getName();
        String[] words = name.trim().split("\\s+");
        if (words.length > 1) {
            String temp = words[0];
            words[0] = words[words.length - 1];
            words[words.length - 1] = temp;
        }
        String tmpx = "";
        for(String x: words) tmpx+=x + " ";
        product.setName(tmpx.trim());
        // Đảo ngược số lượng
        String tmp = product.getQuantity()+"";
        String tmp1 = "";
        for(int i = tmp.length() - 1;i>=0;i--) tmp1+=String.valueOf(tmp.charAt(i));
        product.setQuantity(Integer.parseInt(tmp1));
        //d.
        System.out.println("San pham luc sau: " + product);
        out.writeObject(product);
        out.flush();
        in.close(); out.close(); socket.close();
        //Phải có dòng cuối đóng hết đấy nhé, tránh ngoại lệ
    }
}
KHÁCH HÀNG
[Mã câu hỏi (qCode): 6Tw3qHNF]. Thông tin khách hàng cần thay đổi định dạng lại cho phù hợp với khu vực, cụ thể:
a.                       Tên khách hàng cần được chuẩn hóa theo định dạng mới. Ví dụ: nguyen van hai duong à
DUONG, Nguyen Van Hai
b.                      Ngày sinh của khách hàng hiện đang ở dạng mm-dd-yyyy, cần được chuyển thành định dạng dd/mm/yyyy. Ví dụ: 10-11-2012 à 11/10/2012
c.                       Tài khoản khách hàng là các chữ cái in thường được sinh tự động từ họ tên khách hàng. Ví dụ: nguyen van hai duong à nvhduong
Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectInputStream / ObjectOutputStream) thực hiện gửi/nhận đối tượng khách hàng và chuẩn hóa. Cụ thể:
a. Đối tượng trao đổi là thể hiện của lớp Customer918 được mô tả như sau
•          Tên đầy đủ của lớp: TCP.Customer918
•          Các thuộc tính: id int, code String, name String, dayOfBirth String, userName String
•          Hàm khởi tạo đầy đủ các thuộc tính được liệt kê ở trên
•          Trường dữ liệu: private static final long serialVersionUID = 918;
b.  Tương tác với server theo kịch bản dưới đây:
1)       Gửi đối tượng là một chuỗi gồm mã sinh viên và mã câu hỏi ở định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;F2DA54F3"
2)   Nhận một đối tượng là thể hiện của lớp Customer918 từ server với các thông tin đã được thiết lập
3)   Thay đổi định dạng theo các yêu cầu ở trên và gán vào các thuộc tính tương ứng. Gửi đối tượng đã được sửa đổi lên server
4)    Đóng	socket       	và       	kết       	thúc               	chương     	trình.
Bài làm:
package TCP;
import java.io.*;
import java.net.*;
import TCP.Customer;
public class KhachHang {
    public static void main(String[] args) throws Exception{
        // Kết nối tới server
        Socket socket = new Socket("203.162.10.109", 2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        // a. Gửi mã sinh viên và mã câu hỏi
        String code = "B21DCCN004;6Tw3qHNF";
        out.writeObject(code);
        out.flush();
        // b. Nhận đối tượng Customer từ server
        Customer customer = (Customer) in.readObject();
        System.out.println(customer);
        // c. Chuẩn hóa thông tin khách hàng
        //Chuẩn hoá tên
        String []tenTmp = customer.getName().split("\\s+");
        String tenMoi = "";
        tenMoi+=tenTmp[tenTmp.length - 1].toUpperCase()+", ";
        for(int i = 0;i<tenTmp.length - 1;i++) tenMoi+=Character.toUpperCase(tenTmp[i].charAt(0)) + tenTmp[i].substring(1).toLowerCase() + " ";
        customer.setName(tenMoi.trim());
        //Chuẩn hoá ngày sinh
        String []nsTmp = customer.getDayOfBirth().split("-");
        String nsMoi = nsTmp[1] + "/" + nsTmp[0] + "/" + nsTmp[2];
        customer.setDayOfBirth(nsMoi);
        //Tạo username
        String userMoi = "";
        for(int i = 0;i<tenTmp.length - 1;i++) userMoi+=Character.toLowerCase(tenTmp[i].charAt(0));
        userMoi+=tenTmp[tenTmp.length - 1].toLowerCase();
        customer.setUserName(userMoi);
        // d. Gửi lại đối tượng đã được sửa đổi
        System.out.println(customer);
        out.writeObject(customer);
        out.flush();
    } 
}
ĐỊA CHỈ KHÁCH HÀNG
[Mã câu hỏi (qCode): XtWjagNp].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 809 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectOutputStream/ObjectInputStream) để gửi/nhận và chuẩn hóa thông tin địa chỉ của khách hàng.
Biết rằng lớp TCP.Address có các thuộc tính (id int, code String, addressLine String, city String, postalCode String) và trường dữ liệu private static final long serialVersionUID = 20180801L.
a. Gửi đối tượng là một chuỗi gồm mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;A1B2C3D4"
b. Nhận một đối tượng là thể hiện của lớp TCP.Address từ server. Thực hiện chuẩn hóa thông tin addressLine bằng cách:
•     	Chuẩn hóa addressLine: Viết hoa chữ cái đầu mỗi từ, in thường các chữ còn lại, loại bỏ ký tự đặc biệt và khoảng trắng thừa (ví dụ: "123 nguyen!!! van cu" → "123 Nguyen Van Cu")
•     	Chuẩn hóa postalCode: Chỉ giữ lại số và ký tự "-" ví dụ: "123-456"
c. Gửi đối tượng đã được chuẩn hóa thông tin địa chỉ lên server.
d. Đóng kết nối và kết thúc chương trình.
Bài làm:
import java.io.*;
import java.net.*;
import TCP.Address;
public class DiaChi {
    public static String chuanHoa0(String s){//Viết hoa chữ cái đầu, còn lại thường
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
    public static String chuanHoa1 (String s){ //Chuẩn hoá địa chỉ
        String ans = "";
        String []tmp = s.trim().split("\\s+");
        for(String x: tmp) ans+=chuanHoa0(loaiBo1(x)) + " ";
        return ans;
    }
    public static String loaiBo1 (String s){ //Loại bỏ ký tự đặc biệt
        String ans = "";
        for(char x: s.toCharArray()){
            if(Character.isAlphabetic(x) || Character.isDigit(x)) ans+=String.format("%c", x);
        }
        return ans;
    }
    public static String loaiBo2 (String s){ //Loại bỏ ký tự đặc biệt
        String ans = "";
        for(char x: s.toCharArray()){
            if(Character.isDigit(x) || x=='-') ans+=String.format("%c", x);
        }
        return ans;
    }
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109", 2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        String code = "B22DCCN786;AjecapMw";
        out.writeObject(code);
        out.flush();
        Address ad = (Address)in.readObject();
        System.out.println(ad);
        ad.setAddressLine(chuanHoa1(ad.getAddressLine()));
        ad.setPostalCode(loaiBo2(ad.getPostalCode()));
        System.out.println(ad);
        out.writeObject(ad);
        out.flush();
        in.close();out.close();socket.close();
    }
}
Sửa thông tin sản phẩm:
//[Mã câu hỏi (qCode): R4LLB7BF].  Thông tin khách hàng cần thay đổi định dạng lại cho phù hợp với khu vực, cụ thể:
//a.	Tên khách hàng cần được chuẩn hóa theo định dạng mới. Ví dụ: nguyen van hai duong -> DUONG, Nguyen Van Hai
//b.	Ngày sinh của khách hàng hiện đang ở dạng mm-dd-yyyy, cần được chuyển thành định dạng dd/mm/yyyy. Ví dụ: 10-11-2012 -> 11/10/2012
//c.	Tài khoản khách hàng là các chữ cái in thường được sinh tự động từ họ tên khách hàng. Ví dụ: nguyen van hai duong -> nvhduong
//
//Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectInputStream / ObjectOutputStream) thực hiện gửi/nhận đối tượng khách hàng và chuẩn hóa. Cụ thể:
//a.	Đối tượng trao đổi là thể hiện của lớp Customer được mô tả như sau
//      •	Tên đầy đủ của lớp: TCP.Customer
//      •	Các thuộc tính: id int, code String, name String, dayOfBirth String, userName String
//      •	Hàm khởi tạo đầy đủ các thuộc tính được liệt kê ở trên
//      •	Trường dữ liệu: private static final long serialVersionUID = 20170711L; 
//b.	Tương tác với server theo kịch bản dưới đây:
//	1) Gửi đối tượng là một chuỗi gồm mã sinh viên và mã câu hỏi ở định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;F2DA54F3"
//	2) Nhận một đối tượng là thể hiện của lớp Customer từ server với các thông tin đã được thiết lập
//	3) Thay đổi định dạng theo các yêu cầu ở trên và gán vào các thuộc tính tương ứng.  Gửi đối tượng đã được sửa đổi lên server
//	4) Đóng socket và kết thúc chương trình.
package ObjectStream_use_ObjectInputStream;

import TCP.Customer;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author hoang
 */
public class SuaThongTinCustomer {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109",2209);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        
        String request = "B22DCCN067;R4LLB7BF";
        out.writeObject(request);
        out.flush();
        
        Customer a = (Customer) in.readObject();
        System.out.println(a);
        // xử lý ngày sinh 
        String ns = a.getDayOfBirth();
        String [] part = ns.split("-");
        String nsMoi = part[1] +"/"+part[0] +"/"+part[2];
        a.setDayOfBirth(nsMoi.trim());
        // xử lý username
        String name = a.getName().toLowerCase();
        String [] partName = name.split(" ");
        String dau ="";
        for(int i = 0 ;i < partName.length -1; i ++){
            dau +=  partName[i].charAt(0);
        }
        System.out.println(dau);
        String userName = dau + partName[partName.length-1];
        a.setUserName(userName.trim());
        
        // xử lý tên
        String dauTen = partName[partName.length-1 ].toUpperCase()+", ";
        String tiep = "";
        String sau = "";
        for(int i = 0 ; i < partName.length - 1; i++){
            tiep = Character.toUpperCase(partName[i].charAt(0)) + partName[i].substring(1);
            sau += tiep +" ";
        }
        String tenMoi = dauTen + sau;
        a.setName(tenMoi);
        
        out.writeObject(a);
        out.flush();      
        
        in.close();out.close();socket.close();
    }
}
BÀI LAPTOP:
package ObjectStream_use_ObjectInputStream;

import TCP.Laptop;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author hoang
 */
public class suaLaptop {
    public static void main(String[] args) throws Exception{
        Socket socket = new Socket("203.162.10.109",2209 );
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        
        String request  = "B22DCCN032;eGq2H2IV";
        out.writeObject(request);
        out.flush();
        
        Laptop a =(Laptop) in.readObject();
        System.out.println(a);
        
        String name = a.getName();
        String [] partName = name.split(" ");
        String temp = partName[0];
        partName[0] = partName[partName.length-1];
        partName[partName.length-1] = temp;
        String nameMoi ="";
        for(int i = 0 ; i < partName.length; i++){
            nameMoi  += partName[i] +" ";
        }
        a.setName(nameMoi.trim());
        String b = "" + a.getQuantity();
        String c = "";
        for(int i = b.length() - 1 ; i>=0 ; i--){
            char d = b.charAt(i);
            c += d ;
        }
        int e = Integer.parseInt(c);
        a.setQuantity(e);
        
        out.writeObject(a);
        out.flush();
        
        in.close(); out.close();socket.close();
    }
}


…………………..UDP…………………
GIÁ TRỊ NHỎ NHẤT – GIÁ TRỊ LỚN NHẤT
 [DataType] [Mã câu hỏi (qCode): uWKK8u3W]. Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản: 
a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;DC73CA2E” 
b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;a1,a2,...,a50” - requestId là chuỗi ngẫu nhiên duy nhất - a1 -> a50 là 50 số nguyên ngẫu nhiên 
c. Thực hiện tìm giá trị lớn nhất và giá trị nhỏ nhất thông điệp trong a1 -> a50 và gửi thông điệp lên lên server theo định dạng “requestId;max,min” 
d. Đóng socket và kết thúc chương trình 
Bài làm:
package ThiThuUDP;
import java.io.*;
import java.net.*;
import java.util.*;
public class MaxMin {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;

        // a. Gửi mã sinh viên và mã câu hỏi
        String code = ";B21DCCN319;Bca0Dehp";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        // b. Nhận dữ liệu từ server
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        String tmp = new String(dpNhan.getData()).trim();
        System.out.println(tmp);

        // c. Xử lý chuỗi và gửi lại kết quả
        tmp = tmp.replace(';', ' ');
        tmp = tmp.replace(',', ' ');
        String[] tmp1 = tmp.trim().split("\\s+");
        String rqID = tmp1[0];
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 1; i < tmp1.length; i++) a.add(Integer.parseInt(tmp1[i]));
        Collections.sort(a);
        int nho = a.get(0);
        int lon = a.get(a.size() - 1);
        String res = String.format("%s;%d,%d", rqID, lon, nho); // Sửa ở đây
        System.out.println(res);
        DatagramPacket dpGui1 = new DatagramPacket(res.getBytes(), res.length(), sA, sP);
        socket.send(dpGui1);

        // d. Đóng socket
        socket.close();
    }
}
CHUẨN HOÁ XÂU KÝ TỰ
 [String] [Mã câu hỏi (qCode): tmczgSLy]. Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
 a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;5B35BCC1”
 b. Nhận thông điệp từ server theo định dạng “requestId;data” - requestId là một chuỗi ngẫu nhiên duy nhất - data là chuỗi dữ liệu cần xử lý 
c. Xử lý chuẩn hóa chuỗi đã nhận thành theo nguyên tắc i. Ký tự đầu tiên của từng từ trong chuỗi là in hoa ii. Các ký tự còn lại của chuỗi là in thường Gửi thông điệp chứa chuỗi đã được chuẩn hóa lên server theo định dạng “requestId;data” 
d. Đóng socket và kết thúc chương trình 
Bài làm:
package ThiThuUDP;
import java.io.*;
import java.net.*;
import java.util.*;
public class VietHoa {
    public static void main(String[] args) throws IOException{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        //a.
        String code = ";B21DCCN319;oC4JH4si";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);
        //b.
        byte []buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        String s = new String(dpNhan.getData()).trim();
        System.out.println(s);
        //c.
        s = s.replace(';', ' ');
        String []s1 = s.split("\\s+");
        String rqID = s1[0];
        ArrayList<String>a = new ArrayList<>();
        for(int i = 1;i<s1.length;i++) a.add(s1[i]);
        String res = rqID + ";";
        for(String x: a) res+=Character.toUpperCase(x.charAt(0)) + x.substring(1).toLowerCase() + " ";
        System.out.println(res);
        //
        DatagramPacket dpGui1 = new DatagramPacket(res.getBytes(), res.length(), sA, sP);
        socket.send(dpGui1);
        socket.close();
    }
}
NHỎ THỨ HAI VÀ LỚN THỨ 2 
[DataType] [Mã câu hỏi (qCode): oQifsr90]. Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản: 
a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN004;99D9F604” 
b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;z1,z2,...,z50” requestId là chuỗi ngẫu nhiên duy nhất Trang 3 z1 -> z50 là 50 số nguyên ngẫu nhiên 
c. Thực hiện tính số lớn thứ hai và số nhỏ thứ hai của thông điệp trong z1 -> z50 và gửi thông điệp lên server theo định dạng “requestId;secondMax,secondMin” 
d. Đóng socket và kết thúc chương trình
Bài làm:
package ThiThuUDP;
import java.io.*;
import java.net.*;
import java.util.*;
public class MaxMin2 {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;

        // a. Gửi mã sinh viên và mã câu hỏi
        String code = ";B21DCCN319;Aisji6xy";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        // b. Nhận dữ liệu từ server
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        String tmp = new String(dpNhan.getData()).trim();
        System.out.println(tmp);

        // c. Xử lý chuỗi và gửi lại kết quả
        tmp = tmp.replace(';', ' ');
        tmp = tmp.replace(',', ' ');
        String[] tmp1 = tmp.trim().split("\\s+");
        String rqID = tmp1[0];
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 1; i < tmp1.length; i++) a.add(Integer.parseInt(tmp1[i]));
        Collections.sort(a);
        int nho = a.get(1);
        int lon = a.get(a.size() - 2);
        String res = String.format("%s;%d,%d", rqID, lon, nho); 
        System.out.println(res);
        DatagramPacket dpGui1 = new DatagramPacket(res.getBytes(), res.length(), sA, sP);
        socket.send(dpGui1);

        // d. Đóng socket
        socket.close();
    }
}

BAI_LIET_KE_SNT:
package UDP.B17DCAT176;
import java.net.*;
public class LietKeSNT {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;
        //a.
        String code = ";B17DCAT176;78CCQ6xD";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);
        //b.
        byte []buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        //
        String st = new String(dpNhan.getData());
        System.out.println(st);
        String []sTmp = st.trim().split(";");
        String rI = sTmp[0]; String s1 = sTmp[1];int n = Integer.parseInt(s1.trim());
        //
        String ans = "";int cnt = 0;
        for(int i = 2;i<=1000000;i++){
            if(check(i)){
                cnt++;
                ans+=String.format("%d,", i);
                if(cnt==n) break;
            }
        }
        ans = ans.substring(0, ans.length() - 1);
        ans = rI + ";" + ans;
        System.out.println(ans);
        //Gửi
        DatagramPacket dpGui1 = new DatagramPacket(ans.getBytes(), ans.length(), sA, sP);
        socket.send(dpGui1);
    }
    public static boolean check(int n){
        for(int i = 2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}

Tính tổng chữ số:
//[Mã câu hỏi (qCode): IvY70pDN].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN011;A1F3D5B7".
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;num", với:
//   - requestId là chuỗi ngẫu nhiên duy nhất.
//   - num là một số nguyên lớn.
//
//c. Tính tổng các chữ số trong num và gửi lại tổng này về server theo định dạng "requestId;sumDigits".
//
//d. Đóng socket và kết thúc chương trình.
package luyentap;
import java.net.*;
import java.util.*;
import java.io.*;
import java.math.BigInteger;

/**
 *
 * @author hoang
 */
public class B21DCCN017_IvY70pDN_TinhTongChuSo {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP =2207;
        
        String request = ";B21DCCN017;IvY70pDN";
        DatagramPacket dpGui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(dpGui);
        
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        String data = new String(dpNhan.getData()).trim();
        System.out.println(data);
        String [] part = data.split(";");
        String id = part[0];
        String  num = part[1];
        
        long  tong = 0 ;
//        while(so ){
//            int chuso = (int) (so % 10) ;
//            tong += chuso;
//            so = so  / 10 ;     
//        }

        for(int i = 0; i < num.length(); i++){
            char c = num.charAt(i);
            tong += (c -'0');
        }
        System.out.println(tong);
        
        String result = id + ";" + tong;
        DatagramPacket dpGui2 = new DatagramPacket(result.getBytes(), result.length(), sA, sP);
        socket.send(dpGui2);
        
    }
}

//[Mã câu hỏi (qCode): Rea068Dw].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;DC73CA2E”
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;a1,a2,...,a50” 
//-	requestId là chuỗi ngẫu nhiên duy nhất
//-	a1 -> a50 là 50 số nguyên ngẫu nhiên
//c.	Thực hiện tìm giá trị lớn nhất và giá trị nhỏ nhất thông điệp trong a1 -> a50 và gửi thông điệp lên lên server theo định dạng “requestId;max,min”
//d.	Đóng socket và kết thúc chương trình
package luyentap;
import java.util.*;
import java.net.*;
import java.io.*;
/**
 *
 * @author hoang
 */
public class B21DCCN393_Rea068Dw_TimMinMaxa1dena50 {
    public static void main(String[] args) throws  Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;
        // nhớ là phải có dấu ; ở trc , chứ ko phải như tcp
        String request = ";B21DCCN393;Rea068Dw";
        // tạo gói để gửi đi
        DatagramPacket dpGui =  new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(dpGui);
        
        //nhận về
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        //chuyển thành dạng string đã nhé
        String data = new String(dpNhan.getData()).trim();
        System.out.println(data);
        //oke giờ tách id riêng + chuỗi kia riêng
        String[] part = data.split(";");
        System.out.println(part[1]);
  
        String[] num = part[1].split(",");
        // làm cách này thì quá là phải nhớ hàm , ...
//        int max_gt = Integer.MIN_VALUE;
//        int min_gt = Integer.MAX_VALUE;
//        for(int i = 0 ; i < num.length; i++){
               // chuyen thanh kieu int 
//            int a = Integer.parseInt(num[i].trim());
//            max_gt = Math.max(max_gt, a);
//            min_gt = Math.min(min_gt, a);
//        }

        // cách 2 : tôi sẽ sort rồi lấy vị trí đầu và cuối làm min max là xong
        int [] a = new int[num.length];
        for(int i = 0 ; i < num.length; i++){
            // chuyen thanh kieu int thi moi sort dc 
            a[i] = Integer.parseInt(num[i].trim());
        }
        //hàm sort có sẵn
        Arrays.sort(a);
        int max_gt =a[num.length-1];
        int min_gt = a[0];
        String result =  part[0] +";" + max_gt +","+ min_gt;
        System.out.println(result);
        
        DatagramPacket dpGui2 = new DatagramPacket(result.getBytes(), result.length(), sA, sP);
        socket.send(dpGui2);
        
        socket.close();
        
    }
}

//[Mã câu hỏi (qCode): mxOhTgGI].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN000;XbYdNZ3”.
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;b1,b2”, trong đó:
//    requestId là chuỗi ngẫu nhiên duy nhất.
//    b1 là số nhị phân thứ nhất
//    b2 là số nhị phân thứ hai.
//Ví dụ: requestId;0100011111001101,1101000111110101
//c. Thực hiện tính tổng hai số nhị phân nhận được, chuyển về dạng thập phân và gửi lên server theo định dạng “requestId;sum”
//Kết quả: requestId;72130 
//d. Đóng socket và kết thúc chương trình.
package luyentap;
import java.util.*;
import java.net.*;
import java.io.*;
/**
 *
 * @author hoang
 */
public class B21DCCN393_mxOhTgGI_TinhTong2SoNP {
    public static void main(String[] args) throws Exception{
        // khai báo socket + host + port
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        // gửi lên sv msv + qcode + host và port
        String request  = ";B21DCCN393;mxOhTgGI";
        DatagramPacket dpGui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(dpGui);
        // tạo ra mảng byte để nhận 
        byte[] buffer = new byte[1024];
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);
        
        //chuyển dữ liệu nhận thành string
        String data = new String(dpNhan.getData()).trim();
        System.out.println(data);
        // đâu tiên tách ID và 2 cái xâu ra
        String[] part = data.split(";");
        System.out.println(part[0]);
        // tiếp theo tách thành 2 string a và b 
        String[] bai = part[1].split(",");
        
        
        
        int a = Integer.parseInt(bai[0],2);
        int b = Integer.parseInt(bai[1], 2);
        
        int sum = a + b;
        String sumNp = Integer.toBinaryString(sum);
        System.out.println(sumNp);
        
        String result  = part[0] +";"+ sumNp;
        
        DatagramPacket dpGui2 = new DatagramPacket(result.getBytes(), result.length(), sA, sP);
        socket.send(dpGui2);
        
        socket.close();
                
        
        
    }
}
//[Mã câu hỏi (qCode): OrpIwuRW].  [Loại bỏ ký tự đặc biệt và ký tự trùng giữ nguyên thứ tự xuất hiện]
//Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208 . Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode”. Ví dụ: ";B15DCCN001;B34D51E0"
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;str1;str2".
//•	requestId là chuỗi ngẫu nhiên duy nhất
//•	str1,str2 lần lượt là chuỗi thứ nhất và chuỗi thứ hai
//c.	Loại bỏ các ký tự trong chuỗi thứ nhất mà xuất hiện trong chuỗi thứ hai, giữ nguyên thứ tự xuất hiện. Gửi thông điệp là một chuỗi lên server theo định dạng "requestId;strOutput", trong đó chuỗi strOutput là chuỗi đã được xử lý ở trên.
//d.	Đóng socket và kết thúc chương trình.
package luyentap;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class LoaiBoKiTuTrungTrong2Chuoi {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        
        String request =";B22DCCN032;OrpIwuRW";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), 0, request.length(), sA, sP);
        socket.send(gui);
        
        byte [] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String a = new String(nhan.getData());
        System.out.println(a);
        
        String [] part = a.split(";");
        String s1 = part[1];
        String s2 = part[2];
        String kq1 = "";
        for(int i = 0 ; i < s1.length(); i++){
            char c = s1.charAt(i);
            if(s2.indexOf(c ) == -1 ){
                kq1 += c;
            }
        }
        String kq = part[0] +";" +kq1;
        DatagramPacket gui2 = new DatagramPacket(kq.getBytes(), kq  .length(), sA, sP);
        socket.send(gui2);
   }
}
//[Mã câu hỏi (qCode): OrpIwuRW].  [Loại bỏ ký tự đặc biệt và ký tự trùng giữ nguyên thứ tự xuất hiện]
//Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208 . Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode”. Ví dụ: ";B15DCCN001;B34D51E0"
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;str1;str2".
//•	requestId là chuỗi ngẫu nhiên duy nhất
//•	str1,str2 lần lượt là chuỗi thứ nhất và chuỗi thứ hai
//c.	Loại bỏ các ký tự trong chuỗi thứ nhất mà xuất hiện trong chuỗi thứ hai, giữ nguyên thứ tự xuất hiện. Gửi thông điệp là một chuỗi lên server theo định dạng "requestId;strOutput", trong đó chuỗi strOutput là chuỗi đã được xử lý ở trên.
//d.	Đóng socket và kết thúc chương trình.
package luyentap;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class LoaiBoKiTuTrungTrong2Chuoi {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        
        String request =";B22DCCN032;OrpIwuRW";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), 0, request.length(), sA, sP);
        socket.send(gui);
        
        byte [] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String a = new String(nhan.getData());
        System.out.println(a);
        
        String [] part = a.split(";");
        String s1 = part[1];
        String s2 = part[2];
        String kq1 = "";
        for(int i = 0 ; i < s1.length(); i++){
            char c = s1.charAt(i);
            if(s2.indexOf(c ) == -1 ){
                kq1 += c;
            }
        }
        String kq = part[0] +";" +kq1;
        DatagramPacket gui2 = new DatagramPacket(kq.getBytes(), kq  .length(), sA, sP);
        socket.send(gui2);
   }
}
LOAI BO KY TU TRUNG
package luyentap;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class LoaiBoKyTuTrung {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket= new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        String request = ";B21DCCN414;7yYKeukj";
        DatagramPacket gui1 = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui1);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        String a = new String(nhan.getData());
        System.out.println(a);
        
        String [] chuoi = a.split(";");
        String s1 = chuoi[1].trim();
        String s2 = chuoi[2].trim();
        String kq = "";
        for(int i = 0 ; i < s1.length(); i++){
            char c  = s1.charAt(i);
            if(s2.indexOf(c) == -1 ) kq+= c;
        }
        String kqf = chuoi[0] +";" +kq;
        DatagramPacket gui2 = new DatagramPacket(kqf.getBytes(), kqf.length(), sA, sP);
        socket.send(gui2);
        
   }
}
TỔNG CÁC CHỮ SỐ:
package luyentap;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/**
 *
 * @author hoang
 */
public class tongcacchuso {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket= new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;
        String request = ";B21DCCN414;RG2zAOvT";
        DatagramPacket gui1 = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui1);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        String a = new String(nhan.getData());
        System.out.println(a);
        
        String [] part = a.split(";");
        String num = part[1].trim();
        System.out.println(num);
        int sum = 0 ; 
        for(int i = 0 ; i < num.length(); i++){
            char c = num.charAt(i);
            sum += (int) (c -'0');
        }
        System.out.println(sum);
        String kqf = part[0] +";" +sum;
        DatagramPacket gui2 = new DatagramPacket(kqf.getBytes(), kqf.length(), sA, sP);
        socket.send(gui2);
             
    }
}

//[Mã câu hỏi (qCode): NprWQUhM].  Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN001;5B35BCC1"
//b.	Nhận thông điệp từ server theo định dạng "requestId;data" 
//-	requestId là một chuỗi ngẫu nhiên duy nhất
//-	data là chuỗi dữ liệu cần xử lý
//c.	Xử lý chuẩn hóa chuỗi đã nhận thành theo nguyên tắc 
//i.	Ký tự đầu tiên của từng từ trong chuỗi là in hoa
//ii.	Các ký tự còn lại của chuỗi là in thường
//Gửi thông điệp chứa chuỗi đã được chuẩn hóa lên server theo định dạng "requestId;data"
//d.	Đóng socket và kết thúc chương trình
package String;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class HoaChuDau {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        
        String request = ";B22DCCN019;NprWQUhM";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        String a = new String(buffer, 0, buffer.length);
        System.out.println(a);
        String [] part = a.split(";");
        String [] b = part[1].toLowerCase().trim().split(" ");
        String d = "";
        for(String c : b){
            String dauHoa =Character.toUpperCase(c.charAt(0)) + c.substring(1);
            System.out.println(dauHoa);
            d+= dauHoa+" ";
            
        }
        System.out.println(d);
        String kq = part[0] +";" +d.trim();
        
        DatagramPacket gui2 = new DatagramPacket(kq.getBytes(), kq.length(), sA, sP);
        socket.send(gui2);
    }
}
//[Mã câu hỏi (qCode): 6vEs0jGc].  [Loại bỏ ký tự đặc biệt và ký tự trùng giữ nguyên thứ tự xuất hiện]
//Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208 . Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode”. Ví dụ: ";B15DCCN001;B34D51E0"
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;str1;str2".
//•	requestId là chuỗi ngẫu nhiên duy nhất
//•	str1,str2 lần lượt là chuỗi thứ nhất và chuỗi thứ hai
//c.	Loại bỏ các ký tự trong chuỗi thứ nhất mà xuất hiện trong chuỗi thứ hai, giữ nguyên thứ tự xuất hiện. Gửi thông điệp là một chuỗi lên server theo định dạng "requestId;strOutput", trong đó chuỗi strOutput là chuỗi đã được xử lý ở trên.
//d.	Đóng socket và kết thúc chương trình.
package String;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.Socket;

public class LoaiBoKyTuTrungTrong2Chuoi {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        
        String request = ";B22DCCN008;6vEs0jGc";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String data = new String(nhan.getData());
        System.out.println(data);
        String [] part = data.split(";");
        String id = part[0], s1 = part[1], s2 = part[2];
        
        String kq = "";
        for(int i = 0 ; i < s1.length(); i++){
            char c = s1.charAt(i);
            if(s2.indexOf(c) == -1) kq += c;
        }
        System.out.println(kq);
        String kq2 = id+";" + kq;
        DatagramPacket gui2 = new DatagramPacket(kq2.getBytes(), kq2.length(),sA, sP);
        socket.send(gui2);
        
        socket.close();
        
        
    }
}
//[Mã câu hỏi (qCode): K91T9dJA].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN000;XbYdNZ3”.
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;b1,b2”, trong đó:
//    requestId là chuỗi ngẫu nhiên duy nhất.
//    b1 là số nhị phân thứ nhất
//    b2 là số nhị phân thứ hai.
//Ví dụ: requestId;0100011111001101,1101000111110101
//c. Thực hiện tính tổng hai số nhị phân nhận được, chuyển về dạng thập phân và gửi lên server theo định dạng “requestId;sum”
//Kết quả: requestId;72130 
//d. Đóng socket và kết thúc chương trình.
package String;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class TinhTong2SoNhiPhan {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2208;
        String request = ";B22DCCN067;K91T9dJA";
        DatagramPacket gui1 = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui1);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String a = new String(nhan.getData()).trim();
        System.out.println(a);
        
        String [] part = a.split(";");
        String [] num = part[1].split(",");
        // nhớ là thêm chỉ số 2 
        int sum  = Integer.parseInt(num[0],2) + Integer.parseInt(num[1],2);
        String tong  = "" + sum;
        String kq = part[0] +";"+tong;
        
        System.out.println(kq);
        
        DatagramPacket gui2 = new DatagramPacket(kq.getBytes(), kq.length(), sA, sP);
        socket.send(gui2);
    }
}
//[Mã câu hỏi (qCode): xRvZPmzI].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN009;F3E8B2D4".
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;string", với:
//--- requestId là chuỗi ngẫu nhiên duy nhất.
//--- string là một chuỗi chứa các chuỗi con bị thay đổi vị trí. Ví dụ: "veM3xgA1g:4,IPFfgEanY:5,aWXlSzDwe:2,PHupvPc:3,PR3gH8ahN:6,UEEKHLIt:7,M6dpWTE:1"
//
//c. Xử lý chuỗi xáo trộn và gửi về chuỗi sau khi sắp xếp: "requestId;string". Ví dụ chuỗi đã được xử lý: "M6dpWTE,aWXlSzDwe,PHupvPc,veM3xgA1g,IPFfgEanY,PR3gH8ahN,UEEKHLIt"
//
//d. Đóng socket và kết thúc chương trình.
package Data_Type;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class SapXepChuoiTheoThuTu {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2207;
        
        String request = ";B22DCCN032;xRvZPmzI";
        DatagramPacket gui1 = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui1);
        
        byte [] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String a = new String(nhan.getData());
        System.out.println(a);
        String [] part = a.split(";");
        String [] part2 = part[1].split(",");
        String kq ="";
        for(int i = 0 ; i < part2.length; i++){
            for(int j = 0 ;j < part2[i].length(); j++){
                char c = part2[i].charAt(j);
                if(Character.isDigit(c) && c == i - '0' ) kq += part2[i];
            }
        }
        System.out.println(kq);
        
    }
}
//[Mã câu hỏi (qCode): ScLTRjBZ].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;DC73CA2E”
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;a1,a2,...,a50” 
//-	requestId là chuỗi ngẫu nhiên duy nhất
//-	a1 -> a50 là 50 số nguyên ngẫu nhiên
//c.	Thực hiện tìm giá trị lớn nhất và giá trị nhỏ nhất thông điệp trong a1 -> a50 và gửi thông điệp lên lên server theo định dạng “requestId;max,min”
//d.	Đóng socket và kết thúc chương trình
package Data_Type;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class TimMinMax {
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP =2207;
        
        String request = ";B22DCCN008;ScLTRjBZ";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui);
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String a = new String(nhan.getData());
        System.out.println(a);
        String [] part = a.split(";");
        String [] num = part[1].trim().split(",");
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
        for(String b : num){
            int c = Integer.parseInt(b);
            if(c > max ) max  = c;
            if(c < min) min = c;
        }
        System.out.println(max +" " + min);
        
        String kq = part[0]+";"+max+","+min;
        DatagramPacket gui2 = new DatagramPacket(kq.getBytes(), kq.length(), sA, sP);
        socket.send(gui2);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

//[Mã câu hỏi (qCode): S5v3uFvK].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;73457A17”
//b.	Nhận thông điệp là một chuỗi từ server theo định dạng “requestId;n;A1,A2,...An” , với
//-	requestId là chuỗi ngẫu nhiên duy nhất
//-	n là một số ngẫu nhiên nhỏ hơn 100.
//-            A1, A2 ... Am (m <= n) là các giá trị ngẫu nhiên nhỏ hơn hoặc bằng n và có thể trùng nhau.
//Ex: requestId;10;2,3,5,6,5
//c.	Tìm kiếm các giá trị còn thiếu và gửi lên server theo định dạng “requestId;B1,B2,...,Bm”
//Ex: requestId;1,4,7,8,9,10
//d.	Đóng socket và kết thúc chương trình.
package ktra_udp; // Giả định bạn giữ nguyên package này


import java.util.*; 
import java.net.*;
import java.io.*;

public class S5v3uFvK { // Tên class là mã câu hỏi

    public static void main(String[] args) throws Exception {
        // khai bao socket + luong 
        DatagramSocket socket = new DatagramSocket(); // socket 
        InetAddress sA = InetAddress.getByName("203.162.10.109"); // server Address
        int sP = 2207; // server Port 
        
        // a. Gửi thông điệp msv + qcode
        String code = ";B21DCCN393;S5v3uFvK";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui); // Gửi đi
       
        // b. Nhận thông điệp từ server
        byte[] buffer = new byte[1024]; // Tạo mảng byte để nhận
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan); // Chờ nhận
        
        // Xử lý data nhận về
        // Phải .trim() để xóa các byte rác (ký tự null) ở cuối buffer
        String s_nhan = new String(dpNhan.getData()).trim();
        System.out.println( s_nhan); // In ra để kiểm tra
        
        // c. Xử lý logic và gửi kết quả
        
        // Tách chuỗi nhận được theo dấu ";"
        // parts[0] sẽ là requestId
        // parts[1] sẽ là n
        // parts[2] sẽ là dãy số A1,A2... (nếu có)
        String[] parts = s_nhan.split(";");
        String requestId = parts[0];
        int n = Integer.parseInt(parts[1]); // Lấy số n
        
        // Dùng Set để lưu các số đã có (tự động xử lý việc trùng lặp)
        Set<Integer> daCo = new HashSet<>();
        
      
        String[] daySoNhanDuoc = parts[2].split(",");
        for (String s : daySoNhanDuoc) {
                // Thêm từng số vào Set
                daCo.add(Integer.parseInt(s));
        }
        
        
        // Dùng StringBuilder để xây dựng chuỗi các số còn thiếu
//        StringBuilder soThieu = new StringBuilder();
//        
//        // Duyệt từ 1 đến n
//        for (int i = 1; i <= n; i++) {
//            if (!daCo.contains(i)) {
//                
//                if (soThieu.length() > 0) {
//                    soThieu.append(",");
//                }
//                soThieu.append(i);
//            }
//        }
            

        // không dùng String builder 
        String soThieu = ""; // Khởi tạo là chuỗi rỗng
        
        // Duyệt từ 1 đến n
        for (int i = 1; i <= n; i++) {
            if (!daCo.contains(i)) { // Nếu số i chưa có
                
                // Nếu chuỗi "soThieu" không rỗng (đã thêm số trước đó)
                if (soThieu.length() > 0) { // Hoặc: !soThieu.isEmpty()
                    soThieu += ","; // Nối dấu phẩy
                }
                soThieu += i; // Nối số bị thiếu
            }
        }
        
        // Tạo chuỗi kết quả cuối cùng
        String ketQua = requestId + ";" + soThieu.toString();
        System.out.println( ketQua);
        
        // Gửi kết quả lên server
        DatagramPacket dpGuiKetQua = new DatagramPacket(ketQua.getBytes(), ketQua.length(), sA, sP);
        socket.send(dpGuiKetQua);

 
    }
}

//[Mã câu hỏi (qCode): SHPTvMGm].  Một chương trình server cho phép kết nối qua giao thức UDP tại cổng 2208. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản dưới đây:
//a.	Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN001;5B35BCC1"
//b.	Nhận thông điệp từ server theo định dạng "requestId;data" 
//-	requestId là một chuỗi ngẫu nhiên duy nhất
//-	data là chuỗi dữ liệu cần xử lý
//c.	Xử lý chuẩn hóa chuỗi đã nhận thành theo nguyên tắc 
//i.	Ký tự đầu tiên của từng từ trong chuỗi là in hoa
//ii.	Các ký tự còn lại của chuỗi là in thường
//Gửi thông điệp chứa chuỗi đã được chuẩn hóa lên server theo định dạng "requestId;data"
//d.	Đóng socket và kết thúc chương trình
package ktra_udp; 


import java.util.*;
import java.net.*;
import java.io.*;

public class SHPTvMGm { 

    public static void main(String[] args) throws Exception {
        // khai bao socket + luong 
        DatagramSocket socket = new DatagramSocket(); // socket 
        InetAddress sA = InetAddress.getByName("203.162.10.109"); // server Address
        int sP = 2208; // server Port (theo đề bài)
        
        // a. Gửi thông điệp msv + qcode
        String code = ";B21DCCN393;SHPTvMGm"; // 
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui); // Gửi đi
        
        // b. Nhận thông điệp từ server
        byte[] buffer = new byte[1024]; // Tạo mảng byte để nhận
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan); // Chờ nhận
        
        // Xử lý data nhận về
        String s_nhan = new String(dpNhan.getData()).trim();
        System.out.println( s_nhan); // In ra để kiểm tra
        
        // c. Xử lý logic và gửi kết quả
        
        // Tách chuỗi nhận được theo dấu ";"
        // parts[0] sẽ là requestId
        // parts[1] sẽ là data (chuỗi cần chuẩn hóa)
        // Thêm ,2 để đảm bảo chỉ tách thành 2 phần, phòng trường hợp chuỗi data cũng chứa dấu ;
        String[] parts = s_nhan.split(";", 2); 
        String requestId = parts[0];
        String data = parts[1];
        
       
        // 1. Xóa cách thừa đầu/cuối và chuyển hết về chữ thường
        String cleanData = data.trim().toLowerCase();
        
        // 2. Tách thành các từ (dùng "\\s+" để coi nhiều dấu cách như một)
        String[] words = cleanData.split("\\s+");
        
        // 3. Nối chuỗi lại 
        String processedData = ""; 
        
        // Duyệt qua từng từ
        for (String word : words) {
            
            if (word.isEmpty()) {
                continue; 
            }
            
            // Lấy ký tự đầu -> In hoa
            String firstLetter = word.substring(0, 1).toUpperCase();
            // Lấy phần còn lại của từ (đã là chữ thường)
            String restOfWord = word.substring(1);
            
            // Nối thành từ đã chuẩn hóa
            String capitalizedWord = firstLetter + restOfWord;
            
            // Thêm dấu cách ở giữa các từ (nếu đây không phải từ đầu tiên)
            if (processedData.length() > 0) {
                processedData += " ";
            }
            
            // Thêm từ đã chuẩn hóa vào kết quả
            processedData += capitalizedWord;
        }
        // --- Kết thúc logic chuẩn hóa chuỗi ---

        // Tạo chuỗi kết quả cuối cùng
        String ketQua = requestId + ";" + processedData;
        System.out.println(ketQua);
        
        // Gửi kết quả lên server
        DatagramPacket dpGuiKetQua = new DatagramPacket(ketQua.getBytes(), ketQua.length(), sA, sP);
        socket.send(dpGuiKetQua);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//[Mã câu hỏi (qCode): dG3Zgvjk].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2207. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản:
//
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B15DCCN009;F3E8B2D4".
//
//b. Nhận thông điệp là một chuỗi từ server theo định dạng "requestId;string", với:
//--- requestId là chuỗi ngẫu nhiên duy nhất.
//--- string là một chuỗi chứa các chuỗi con bị thay đổi vị trí. Ví dụ: "veM3xgA1g:4,IPFfgEanY:5,aWXlSzDwe:2,PHupvPc:3,PR3gH8ahN:6,UEEKHLIt:7,M6dpWTE:1"
//
//c. Xử lý chuỗi xáo trộn và gửi về chuỗi sau khi sắp xếp: "requestId;string". Ví dụ chuỗi đã được xử lý: "M6dpWTE,aWXlSzDwe,PHupvPc,veM3xgA1g,IPFfgEanY,PR3gH8ahN,UEEKHLIt"
//
//d. Đóng socket và kết thúc chương trình.
package ktra_udp;
import java.util.*;
import java.net.*;
import java.io.*;
/**
 *
 * @author hoang
 */
public class dG3Zgvjk {
    public static void main(String[] args) throws Exception {
        // khai bao socket + luong 
        DatagramSocket socket = new DatagramSocket(); // socket 
        InetAddress sA = InetAddress.getByName("203.162.10.109"); // server Address
        int sP = 2207; // server Port (theo đề bài)
        
        // a. Gửi thông điệp msv + qcode
        String code = ";B21DCCN393;dG3Zgvjk"; // Dùng qCode của bài này
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui); // Gửi đi
        
        // b. Nhận thông điệp từ server
        byte[] buffer = new byte[1024]; // Tạo mảng byte để nhận
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan); // Chờ nhận
        
        // Xử lý data nhận về
        String s_nhan = new String(dpNhan.getData()).trim();
        System.out.println("Nhan tu server: " + s_nhan); // In ra để kiểm tra
        
        // c. Xử lý logic và gửi kết quả
        
        // Tách chuỗi nhận được theo dấu ";"
        // parts[0] sẽ là requestId
        // parts[1] sẽ là chuỗi xáo trộn
        String[] parts = s_nhan.split(";");
        String requestId = parts[0];
        
        // Lấy ra chuỗi xáo trộn, ví dụ: "veM3xgA1g:4,IPFfgEanY:5,..."
        String jumbledString = parts[1];
        
        // Tách các cặp "chuoi:vitri" bằng dấu phẩy
        String[] pairs = jumbledString.split(",");
        
        // Tạo một mảng String để lưu kết quả đã sắp xếp
        // Kích thước của mảng bằng số lượng cặp
        String[] sortedStrings = new String[pairs.length];
        
        // Duyệt qua từng cặp
        for (String pair : pairs) {
            // Tách cặp thành "chuoi" và "vitri" bằng dấu hai chấm
            // pairItem[0] = "veM3xgA1g"
            // pairItem[1] = "4"
            String[] pairItem = pair.split(":");
            
            String str = pairItem[0]; // Lấy chuỗi
            int pos = Integer.parseInt(pairItem[1]); // Lấy vị trí (dạng số)
            
            // Vị trí server cho là 1-based (bắt đầu từ 1)
            // Chỉ số mảng (array index) là 0-based (bắt đầu từ 0)
            // Nên ta lưu chuỗi vào mảng tại vị trí (pos - 1)
            sortedStrings[pos - 1] = str;
        }
        
        // Nối mảng đã sắp xếp lại thành một chuỗi
        // (Không dùng StringBuilder theo ý bạn)
        String resultString = "";
        
        // Duyệt qua mảng đã sắp xếp
        for (String s : sortedStrings) {
            // Nếu đây không phải chuỗi đầu tiên, thêm dấu phẩy
            if (resultString.length() > 0) {
                resultString += ",";
            }
            // Nối chuỗi
            resultString += s;
        }

        // Tạo chuỗi kết quả cuối cùng
        String ketQua = requestId + ";" + resultString;
        System.out.println( ketQua);
        
        // Gửi kết quả lên server
        DatagramPacket dpGuiKetQua = new DatagramPacket(ketQua.getBytes(), ketQua.length(), sA, sP);
        socket.send(dpGuiKetQua);

        
    }
}

OBJECT_UDP
PRODUCT:
[Object] [Mã câu hỏi (qCode): kZqFKEDL]. Thông tin sản phẩm vì một lý do nào đó đã bị sửa đổi thành không đúng, cụ thể: a. Tên sản phẩm bị đổi ngược từ đầu tiên và từ cuối cùng, ví dụ: “lenovo thinkpad T520” bị chuyển thành “T520 thinkpad lenovo” b. Số lượng sản phẩm cũng bị đảo ngược giá trị, ví dụ từ 9981 thành 1899 Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2209. Yêu cầu là xây dựng một chương trình client giao tiếp với server để gửi/nhận các sản phẩm theo mô tả dưới đây: a. Đối tượng trao đổi là thể hiện của lớp Product được mô tả như sau • Tên đầy đủ của lớp: UDP.Product • Các thuộc tính: id String, code String, name String, quantity int • Một hàm khởi tạo có đầy đủ các thuộc tính được liệt kê ở trên • Trường dữ liệu: private static final long serialVersionUID = 20161107; b. Giao tiếp với server theo kịch bản Trang 2 • Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng “;studentCode;qCode”. Ví dụ: “;B15DCCN001;EE29C059” • Nhận thông điệp chứa: 08 byte đầu chứa chuỗi requestId, các byte còn lại chứa một đối tượng là thể hiện của lớp Product từ server. Trong đối tượng này, các thuộc tính id, name và quantity đã được thiết lập giá trị. • Sửa các thông tin sai của đối tượng về tên và số lượng như mô tả ở trên và gửi đối tượng vừa được sửa đổi lên server theo cấu trúc: 08 byte đầu chứa chuỗi requestId và các byte còn lại chứa đối tượng Product đã được sửa đổi. • Đóng socket và kết thúc chương trình. 
Bài làm:
package UDP.B21DCCN001;
import UDP.Product;
import java.io.*;
import java.net.*;
public class SanPham {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2209;
        // a. Gửi mã sinh viên và mã câu hỏi
        String code = ";B21DCCN001;OX8O73nD ";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        //b. Nhận cả gói tin (Như các bài khác) rồi chia đôi
        byte[] buffer = new byte[2048];  
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);

        // Lấy phần requestId (08 byte đầu)
        String reId = new String(dpNhan.getData(), 0, 8);
        System.out.println("Request ID: " + reId);

        // Lấy phần Product (byte còn lại)
        ByteArrayInputStream bais = new ByteArrayInputStream(dpNhan.getData(), 8, dpNhan.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Product product = (Product) ois.readObject();
        System.out.println("Nhận sản phẩm: " + product);

        // c. Chỉnh sửa đối tượng Product theo yêu cầu
        String name = product.getName();
        String[] words = name.trim().split("\\s+");
        if (words.length > 1) {
            String temp = words[0];
            words[0] = words[words.length - 1];
            words[words.length - 1] = temp;
        }
        String tmpx = "";
        for(String x: words) tmpx+=x + " ";
        product.setName(tmpx.trim());

        // Đảo ngược số lượng
        String tmp = String.valueOf(product.getQuantity());
        String tmp1 = "";
        for(int i = tmp.length() - 1;i>=0;i--) tmp1+=String.valueOf(tmp.charAt(i));
        product.setQuantity(Integer.parseInt(tmp1));
        System.out.println("Sản phẩm sau khi chỉnh sửa: " + product);

        // d. Gửi lại đối tượng Product đã sửa cùng requestId lên server
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(product);
        oos.flush();

        // Tạo mảng sendData mới
        byte[] sendData = new byte[8 + baos.size()];                
        System.arraycopy(reId.getBytes(), 0, sendData, 0, 8);
        System.arraycopy(baos.toByteArray(), 0, sendData, 8, baos.size());
        DatagramPacket dpGuiLai = new DatagramPacket(sendData, sendData.length, sA, sP);
        socket.send(dpGuiLai);
    }
}

KHACHHANG:
package UDP.B17DCAT176;
import UDP.Customer;
import java.io.*;
import java.net.*;
public class KhachHang {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2209;
        // a. Gửi mã sinh viên và mã câu hỏi
        String code = ";B17DCAT176;OH7rzusB";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        //b. Nhận cả gói tin (Như các bài khác) rồi chia đôi
        byte[] buffer = new byte[2048];  
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);

        // Lấy phần requestId (08 byte đầu)
        String reId = new String(dpNhan.getData(), 0, 8);
        System.out.println("Request ID: " + reId);

        // Lấy (byte còn lại)
        ByteArrayInputStream bais = new ByteArrayInputStream(dpNhan.getData(), 8, dpNhan.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Customer customer = (Customer) ois.readObject();
        System.out.println(customer);

        // c. Chỉnh sửa đối tượng theo yêu cầu
        //Chuẩn hoá tên
        String []tenTmp = customer.getName().split("\\s+");
        String tenMoi = "";
        tenMoi+=tenTmp[tenTmp.length - 1].toUpperCase()+", ";
        for(int i = 0;i<tenTmp.length - 1;i++) tenMoi+=Character.toUpperCase(tenTmp[i].charAt(0)) + tenTmp[i].substring(1).toLowerCase() + " ";
        customer.setName(tenMoi.trim());
        //Chuẩn hoá ngày sinh
        String []nsTmp = customer.getDayOfBirth().split("-");
        String nsMoi = nsTmp[1] + "/" + nsTmp[0] + "/" + nsTmp[2];
        customer.setDayOfBirth(nsMoi);
        //Tạo username
        String userMoi = "";
        for(int i = 0;i<tenTmp.length - 1;i++) userMoi+=Character.toLowerCase(tenTmp[i].charAt(0));
        userMoi+=tenTmp[tenTmp.length - 1].toLowerCase();
        customer.setUserName(userMoi);
        
        // d. Gửi lại đối tượng Product đã sửa cùng requestId lên server
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(customer);
        oos.flush();

        // Tạo mảng sendData mới
        byte[] sendData = new byte[8 + baos.size()];                
        System.arraycopy(reId.getBytes(), 0, sendData, 0, 8);
        System.arraycopy(baos.toByteArray(), 0, sendData, 8, baos.size());
        DatagramPacket dpGuiLai = new DatagramPacket(sendData, sendData.length, sA, sP);
        socket.send(dpGuiLai);
    }
}
SINHVIEN:
package UDP.B21DCCN001;
import UDP.Student;
import java.io.*;
import java.net.*;
public class QLSinhVien {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2209;
        // a. Gửi mã sinh viên và mã câu hỏi
        String code = ";B21DCCN001;QABGDFxd";
        DatagramPacket dpGui = new DatagramPacket(code.getBytes(), code.length(), sA, sP);
        socket.send(dpGui);

        //b. Nhận cả gói tin (Như các bài khác) rồi chia đôi
        byte[] buffer = new byte[2048];  
        DatagramPacket dpNhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(dpNhan);

        // Lấy phần requestId (08 byte đầu)
        String reId = new String(dpNhan.getData(), 0, 8);
        System.out.println("Request ID: " + reId);

        // Lấy (byte còn lại)
        ByteArrayInputStream bais = new ByteArrayInputStream(dpNhan.getData(), 8, dpNhan.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Student student = (Student) ois.readObject();
        System.out.println(student);

        // c. Chỉnh sửa đối tượng theo yêu cầu
        //Chuẩn hoá tên
        String name = student.getName();
        String[] words = name.trim().split("\\s+");
        name = "";
        for(String x: words) name+=Character.toUpperCase(x.charAt(0)) + x.substring(1).toLowerCase() + " ";
        student.setName(name.trim());
        //Tạo email
        String email = words[words.length - 1].toLowerCase();
        for(int i = 0;i<words.length - 1;i++) email+=Character.toLowerCase(words[i].charAt(0));
        email+="@ptit.edu.vn";
        student.setEmail(email);
        System.out.println(student);
        
        // d. Gửi lại đối tượng Product đã sửa cùng requestId lên server
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(student);
        oos.flush();

        // Tạo mảng sendData mới
        byte[] sendData = new byte[8 + baos.size()];                
        System.arraycopy(reId.getBytes(), 0, sendData, 0, 8);
        System.arraycopy(baos.toByteArray(), 0, sendData, 8, baos.size());
        DatagramPacket dpGuiLai = new DatagramPacket(sendData, sendData.length, sA, sP);
        socket.send(dpGuiLai);
    }
}
EMPLOYEE
//[Mã câu hỏi (qCode): 78vGdYBV].  Một chương trình server cho phép giao tiếp qua giao thức UDP tại cổng 2209. Yêu cầu là xây dựng một chương trình client trao đổi thông tin với server theo kịch bản sau:
//Đối tượng trao đổi là thể hiện của lớp UDP.Employee được mô tả:
//    Tên đầy đủ lớp: UDP.Employee
//    Các thuộc tính: id (String), name (String), salary (double), hireDate (String)
//    Hàm khởi tạo:
//        public Employee(String id, String name, double salary, String hireDate)
//    Trường dữ liệu: private static final long serialVersionUID = 20261107L
//
//Thực hiện:
//a. Gửi thông điệp là một chuỗi chứa mã sinh viên và mã câu hỏi theo định dạng ";studentCode;qCode". Ví dụ: ";B23DCCN006;ITleSdqV"
//b. Nhận thông điệp chứa: 08 byte đầu chứa chuỗi requestId, các byte còn lại chứa một đối tượng là thể hiện của lớp Employee từ server. Trong đó, các thuộc tính id, name, salary và hireDate đã được thiết lập sẵn.
//c. Thực hiện:
//    Chuẩn hóa name: viết hoa chữ cái đầu của mỗi từ, ví dụ "john doe" thành "John Doe".
//    Tăng salary: tăng x% lương, với x bằng tổng các chữ số của năm sinh.
//    Chuyển đổi hireDate từ định dạng yyyy-mm-dd sang dd/mm/yyyy. Ví dụ: "2023-07-15" thành "15/07/2023".
//    Gửi lại đối tượng đã được chuẩn hóa về server với cấu trúc: 08 byte đầu chứa chuỗi requestId và các byte còn lại chứa đối tượng Employee đã được sửa đổi.
//d. Đóng socket và kết thúc chương trình.
Bài làm:
package Object;

import UDP.Employee;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class SuaThongTinEmployee {
    public static void main(String[] args)throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress sA = InetAddress.getByName("203.162.10.109");
        int sP = 2209;
        
        String request = ";B22DCCN008;78vGdYBV";
        DatagramPacket gui = new DatagramPacket(request.getBytes(), request.length(), sA, sP);
        socket.send(gui);
        
        
        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);
        
        String id = new String(nhan.getData(), 0, 8);
        System.out.println(id );
        
        ByteArrayInputStream byte2 =new ByteArrayInputStream(nhan.getData(),8,nhan.getLength()-8);
        ObjectInputStream ois =new ObjectInputStream(byte2);
        
        Employee a = (Employee) ois.readObject();
        System.out.println(a);
        // xu ly de bai
        // xu ly name 
        String name = a.getName().toLowerCase();
        String namemoi = "";
        String [] partName = name.split(" ");
        for(String b : partName){
            String dau = Character.toUpperCase(b.charAt(0)) + b.substring(1,b.length());
            namemoi += dau +" ";
        }
        System.out.println(namemoi);
        a.setName(namemoi.trim());
        // luong
        String ns = a.getHireDate();
        
        // ns 
        String [] partns = ns.split("-");
        String nsmoi = partns[2] +"/" + partns[1] +"/"+partns[0];
        System.out.println(nsmoi);
        
        
        
        a.setHireDate(nsmoi);
        
        // luong
        int sum = 0 ; 
        for(int i = 0 ; i < partns[0].length(); i++){
            char c = partns[0].charAt(i);
            if(Character.isDigit(c)){
                sum += (c - '0');
            }
            
        }
        System.out.println(sum);
        double luongmoi = a.getSalary() * (1 + (sum / 100.0));
        double luongmoi2 = (double) Math.round(luongmoi * 100) / 100;
        System.out.println(luongmoi2);
        a.setSalary(luongmoi2);
        
        ByteArrayOutputStream byte3 =new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(byte3);
        oos.writeObject(a);
        
        byte[] guikq = new byte[8 + byte3.size()];
        System.arraycopy(id.getBytes(), 0, guikq, 0, 8);
        System.arraycopy(byte3.toByteArray(), 0, guikq, 8, byte3.size());
        DatagramPacket gui2 =new DatagramPacket(guikq, guikq.length, sA, sP);
        socket.send(gui2);
                

    }
}


