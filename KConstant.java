/**
 * コンスタント
 * <pre>
 * 各クラスで利用する定数は、当インターフェースでまとめます。
 * </pre>
 */
public interface KConstant {

	// 画面のデフォルトの大きさ
	public		int			WIDTH					= 600;
	public		int			HEIGHT					= 600;

	// レイアウト層数
	public		int			LAYOUT_COUNT			= 11;

	// レイアウト
	public		int			LAYOUT_TEXT				= 10;
	public		int			LAYOUT_TEKI_UP			= 9;
	public		int			LAYOUT_JIBUN			= 8;
	public		int			LAYOUT_KOKA				= 7;
	public		int			LAYOUT_TEKI				= 6;
	public		int			LAYOUT_JIMEN_2			= 5;
	public		int			LAYOUT_JIMEN_1			= 4;
	public		int			LAYOUT_JIMEN_0			= 3;
	public		int			LAYOUT_STAR				= 2;
	public		int			LAYOUT_BACKGROUND		= 1;
	public		int			LAYOUT_MEDIA			= 0;

	// スプライト固有の番号
	public static final int			N00				=   -1;
	public static final int			J01				=   10;
	public static final int			J02				=   20;
	public static final int			J03				=   30;
	public static final int			J04_00			=   40;
	public static final int			J04_01			=   41;
	public static final int			J04_02			=   42;
	public static final int			J04_03			=   43;
	public static final int			J05				=   50;
	public static final int			J06				=   60;
	public static final int			J07				=   70;
	public static final int			J08				=   80;
	public static final int			J11				=  110;
	public static final int			J12				=  120;
	public static final int			J21				=  210;
	public static final int			J22				=  220;
	public static final int			J31				=  310;
	public static final int			J32				=  320;
	public static final int			J33				=  330;
	public static final int			J34				=  340;
	public static final int			J35				=  350;
	public static final int			J36				=  360;
	public static final int			J40				=  400;
	public static final int			J41_0			=  410;
	public static final int			J41_1			=  411;
	public static final int			J42_0			=  420;
	public static final int			J42_1			=  421;
	public static final int			J80				=  800;
	public static final int			G01				= 1010;
	public static final int			G11				= 1110;
	public static final int			G12				= 1120;
	public static final int			G31				= 1310;
	public static final int			G32_0			= 1320;
	public static final int			G32_1			= 1321;
	public static final int			G32_2			= 1322;
	public static final int			G32_3			= 1323;
	public static final int			G33				= 1330;
	public static final int			G34				= 1340;
	public static final int			G35				= 1350;
	public static final int			G36				= 1360;
	public static final int			G39				= 1390;
	public static final int			G41				= 1410;
	public static final int			G51				= 1510;
	public static final int			G52				= 1520;
	public static final int			G61				= 1610;
	public static final int			G62				= 1620;
	public static final int			G63				= 1630;
	public static final int			G64				= 1640;
	public static final int			G71				= 1710;
	public static final int			G72				= 1720;
	public static final int			G81				= 1810;
	public static final int			G82				= 1820;
	public static final int			G83_U			= 1830;
	public static final int			G83_D			= 1831;
	public static final int			G83_L			= 1832;
	public static final int			G83_R			= 1833;
	public static final int			K01_00			= 5100;
	public static final int			K01_01			= 5101;
	public static final int			K01_02			= 5102;
	public static final int			K01_03			= 5103;
	public static final int			K01_04			= 5104;
	public static final int			K01_05			= 5105;
	public static final int			K01_06			= 5106;
	public static final int			K01_07			= 5107;
	public static final int			K01_08			= 5108;
	public static final int			K01_10			= 5110;
	public static final int			K01_11			= 5111;
	public static final int			K01_12			= 5112;
	public static final int			K01_13			= 5113;
	public static final int			K01_14			= 5114;
	public static final int			K01_15			= 5115;
	public static final int			K01_16			= 5116;
	public static final int			K01_17			= 5117;
	public static final int			K01_18			= 5118;
	public static final int			K01_19			= 5119;
	public static final int			K01_20			= 5120;
	public static final int			K01_21			= 5121;
	public static final int			K01_22			= 5122;
	public static final int			K01_23			= 5123;
	public static final int			K01_24			= 5124;
	public static final int			K01_25			= 5125;
	public static final int			K01_26			= 5126;
	public static final int			K02_CC			= 5201;
	public static final int			K02_UU			= 5202;
	public static final int			K02_DD			= 5203;
	public static final int			K02_LL			= 5204;
	public static final int			K02_RR			= 5205;
	public static final int			K02_UR			= 5206;
	public static final int			K02_DR			= 5207;
	public static final int			K02_DL			= 5208;
	public static final int			K02_UL			= 5209;
	public static final int			K03_B0			= 5300;
	public static final int			K03_B1			= 5301;
	public static final int			K03_B2			= 5302;
	public static final int			K03_B3			= 5303;
	public static final int			K03_B4			= 5304;
	public static final int			K03_B5			= 5305;
	public static final int			K03_B6			= 5306;
	public static final int			K03_B7			= 5307;
	public static final int			K03_B8			= 5308;
	public static final int			K03_B9			= 5309;
	public static final int			K03_BA			= 5310;
	public static final int			K03_BB			= 5311;
	public static final int			K03_BC			= 5312;
	public static final int			K03_BD			= 5313;
	public static final int			T15				= 11500;
	public static final int			T16				= 11600;
	public static final int			T54_L0			= 15400;
	public static final int			T54_L1			= 15401;
	public static final int			T54_R0			= 15410;
	public static final int			T54_R1			= 15411;
	public static final int			T55_0			= 15500;
	public static final int			T55_L			= 15501;
	public static final int			T55_R			= 15502;
	public static final int			T56				= 15600;

	public static final int			GROUP_K01		= 100001;
	public static final int			GROUP_K02		= 100002;
	public static final int			GROUP_K03		= 100003;
	public static final int			GROUP_K04		= 100004;
	public static final int			GROUP_K05		= 100005;
	public static final int			GROUP_K06		= 100006;
	public static final int			GROUP_K07		= 100007;
	public static final int			GROUP_K08		= 100008;
	public static final int			GROUP_K09		= 100009;
	public static final int			GROUP_K10		= 100010;
	public static final int			GROUP_K11		= 100011;
	public static final int			GROUP_K12		= 100012;

}
