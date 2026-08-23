package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class shap {
private static shap mostCurrent = new shap();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static double[] _featuremedian = null;
public b4a.example.main _main = null;
public b4a.example.xgboost _xgboost = null;
public b4a.example.plot _plot = null;
public static double[]  _calculateshap(anywheresoftware.b4a.BA _ba,double[] _x) throws Exception{
int _m = 0;
double[] _shap = null;
int _i = 0;
double _phi = 0;
int _subset = 0;
int _s = 0;
double _weight = 0;
double[] _xs = null;
int _j = 0;
double _preds = 0;
double _predsi = 0;
double _marginal = 0;
 //BA.debugLineNum = 11;BA.debugLine="Public Sub CalculateSHAP(x() As Double) As Double(";
 //BA.debugLineNum = 12;BA.debugLine="Dim M As Int = 8";
_m = (int) (8);
 //BA.debugLineNum = 14;BA.debugLine="Dim shap(M) As Double";
_shap = new double[_m];
;
 //BA.debugLineNum = 19;BA.debugLine="For i = 0 To M - 1";
{
final int step3 = 1;
final int limit3 = (int) (_m-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 21;BA.debugLine="Dim phi As Double = 0";
_phi = 0;
 //BA.debugLineNum = 26;BA.debugLine="For subset = 0 To Bit.ShiftLeft(1, M) - 1";
{
final int step5 = 1;
final int limit5 = (int) (anywheresoftware.b4a.keywords.Common.Bit.ShiftLeft((int) (1),_m)-1);
_subset = (int) (0) ;
for (;_subset <= limit5 ;_subset = _subset + step5 ) {
 //BA.debugLineNum = 28;BA.debugLine="If Bit.And(subset, _                 Bit.ShiftL";
if (anywheresoftware.b4a.keywords.Common.Bit.And(_subset,anywheresoftware.b4a.keywords.Common.Bit.ShiftLeft((int) (1),_i))!=0) { 
if (true) continue;};
 //BA.debugLineNum = 32;BA.debugLine="Dim s As Int = CountBits(subset)";
_s = _countbits(_ba,_subset);
 //BA.debugLineNum = 35;BA.debugLine="Dim weight As Double = _                 Factor";
_weight = _factorial(_ba,_s)*_factorial(_ba,(int) (_m-_s-1))/(double)_factorial(_ba,_m);
 //BA.debugLineNum = 43;BA.debugLine="Dim xS(8) As Double";
_xs = new double[(int) (8)];
;
 //BA.debugLineNum = 45;BA.debugLine="For j = 0 To M - 1";
{
final int step10 = 1;
final int limit10 = (int) (_m-1);
_j = (int) (0) ;
for (;_j <= limit10 ;_j = _j + step10 ) {
 //BA.debugLineNum = 47;BA.debugLine="If Bit.And(subset, _                     Bit.S";
if (anywheresoftware.b4a.keywords.Common.Bit.And(_subset,anywheresoftware.b4a.keywords.Common.Bit.ShiftLeft((int) (1),_j))!=0) { 
 //BA.debugLineNum = 50;BA.debugLine="xS(j) = x(j)";
_xs[_j] = _x[_j];
 }else {
 //BA.debugLineNum = 54;BA.debugLine="xS(j) = FeatureMedian(j)";
_xs[_j] = _featuremedian[_j];
 };
 }
};
 //BA.debugLineNum = 60;BA.debugLine="Dim predS As Double = _                 XGBoost";
_preds = mostCurrent._xgboost._predict /*double*/ (_ba,_xs);
 //BA.debugLineNum = 66;BA.debugLine="xS(i) = x(i)";
_xs[_i] = _x[_i];
 //BA.debugLineNum = 68;BA.debugLine="Dim predSi As Double = _                 XGBoos";
_predsi = mostCurrent._xgboost._predict /*double*/ (_ba,_xs);
 //BA.debugLineNum = 71;BA.debugLine="Dim marginal As Double = _                 pred";
_marginal = _predsi-_preds;
 //BA.debugLineNum = 74;BA.debugLine="phi = phi + weight * marginal";
_phi = _phi+_weight*_marginal;
 }
};
 //BA.debugLineNum = 78;BA.debugLine="shap(i) = phi";
_shap[_i] = _phi;
 }
};
 //BA.debugLineNum = 82;BA.debugLine="Return shap";
if (true) return _shap;
 //BA.debugLineNum = 84;BA.debugLine="End Sub";
return null;
}
public static int  _countbits(anywheresoftware.b4a.BA _ba,int _x) throws Exception{
int _cnt = 0;
 //BA.debugLineNum = 89;BA.debugLine="Private Sub CountBits(x As Int) As Int";
 //BA.debugLineNum = 91;BA.debugLine="Dim cnt As Int = 0";
_cnt = (int) (0);
 //BA.debugLineNum = 93;BA.debugLine="Do While x > 0";
while (_x>0) {
 //BA.debugLineNum = 95;BA.debugLine="If Bit.And(x,1) = 1 Then";
if (anywheresoftware.b4a.keywords.Common.Bit.And(_x,(int) (1))==1) { 
 //BA.debugLineNum = 96;BA.debugLine="cnt = cnt + 1";
_cnt = (int) (_cnt+1);
 };
 //BA.debugLineNum = 99;BA.debugLine="x = Bit.UnsignedShiftRight(x,1)";
_x = anywheresoftware.b4a.keywords.Common.Bit.UnsignedShiftRight(_x,(int) (1));
 }
;
 //BA.debugLineNum = 103;BA.debugLine="Return cnt";
if (true) return _cnt;
 //BA.debugLineNum = 105;BA.debugLine="End Sub";
return 0;
}
public static anywheresoftware.b4a.objects.collections.Map  _explainprediction(anywheresoftware.b4a.BA _ba,double[] _x) throws Exception{
anywheresoftware.b4a.objects.collections.Map _result = null;
double[] _shap = null;
double[] _basex = null;
int _i = 0;
double _basevalue = 0;
double _pred = 0;
double _sumpred = 0;
 //BA.debugLineNum = 127;BA.debugLine="Public Sub ExplainPrediction(x() As Double) As Map";
 //BA.debugLineNum = 129;BA.debugLine="Dim result As Map";
_result = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 130;BA.debugLine="result.Initialize";
_result.Initialize();
 //BA.debugLineNum = 132;BA.debugLine="Dim shap() As Double = _         CalculateSHAP(x)";
_shap = _calculateshap(_ba,_x);
 //BA.debugLineNum = 136;BA.debugLine="Dim baseX(8) As Double";
_basex = new double[(int) (8)];
;
 //BA.debugLineNum = 138;BA.debugLine="For i = 0 To 7";
{
final int step5 = 1;
final int limit5 = (int) (7);
_i = (int) (0) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 139;BA.debugLine="baseX(i) = FeatureMedian(i)";
_basex[_i] = _featuremedian[_i];
 }
};
 //BA.debugLineNum = 142;BA.debugLine="Dim baseValue As Double = _         XGBoost.Predi";
_basevalue = mostCurrent._xgboost._predict /*double*/ (_ba,_basex);
 //BA.debugLineNum = 145;BA.debugLine="Dim pred As Double = _         XGBoost.Predict(x)";
_pred = mostCurrent._xgboost._predict /*double*/ (_ba,_x);
 //BA.debugLineNum = 148;BA.debugLine="Dim sumPred As Double = baseValue";
_sumpred = _basevalue;
 //BA.debugLineNum = 150;BA.debugLine="For i = 0 To 7";
{
final int step11 = 1;
final int limit11 = (int) (7);
_i = (int) (0) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 151;BA.debugLine="sumPred = sumPred + shap(i)";
_sumpred = _sumpred+_shap[_i];
 }
};
 //BA.debugLineNum = 154;BA.debugLine="result.Put(\"base_value\", baseValue)";
_result.Put((Object)("base_value"),(Object)(_basevalue));
 //BA.debugLineNum = 155;BA.debugLine="result.Put(\"prediction\", pred)";
_result.Put((Object)("prediction"),(Object)(_pred));
 //BA.debugLineNum = 156;BA.debugLine="result.Put(\"sum_prediction\", sumPred)";
_result.Put((Object)("sum_prediction"),(Object)(_sumpred));
 //BA.debugLineNum = 157;BA.debugLine="result.Put(\"shap_values\", shap)";
_result.Put((Object)("shap_values"),(Object)(_shap));
 //BA.debugLineNum = 159;BA.debugLine="Return result";
if (true) return _result;
 //BA.debugLineNum = 161;BA.debugLine="End Sub";
return null;
}
public static double  _factorial(anywheresoftware.b4a.BA _ba,int _n) throws Exception{
double _f = 0;
int _i = 0;
 //BA.debugLineNum = 110;BA.debugLine="Private Sub Factorial(n As Int) As Double";
 //BA.debugLineNum = 112;BA.debugLine="If n <= 1 Then Return 1";
if (_n<=1) { 
if (true) return 1;};
 //BA.debugLineNum = 114;BA.debugLine="Dim f As Double = 1";
_f = 1;
 //BA.debugLineNum = 116;BA.debugLine="For i = 2 To n";
{
final int step3 = 1;
final int limit3 = _n;
_i = (int) (2) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 117;BA.debugLine="f = f * i";
_f = _f*_i;
 }
};
 //BA.debugLineNum = 120;BA.debugLine="Return f";
if (true) return _f;
 //BA.debugLineNum = 122;BA.debugLine="End Sub";
return 0;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 4;BA.debugLine="Private FeatureMedian(8) As Double= Array As Doub";
_featuremedian = new double[]{250,0,0,182,3.3,1005.6,750,28};
 //BA.debugLineNum = 6;BA.debugLine="End Sub";
return "";
}
}
