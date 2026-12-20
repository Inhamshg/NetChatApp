package com.netchat.app;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
import android.graphics.drawable.ColorDrawable;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import android.content.pm.PackageManager;
import android.Manifest;

public class HomeActivity extends AppCompatActivity {
	
	public final int REQ_CD_FILEPICKER = 101;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private FloatingActionButton _fab;
	private DrawerLayout _drawer;
	private double Position = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private String childKey = "";
	private String ID = "";
	private HashMap<String, Object> Writing = new HashMap<>();
	private HashMap<String, Object> Datating = new HashMap<>();
	private String msg = "";
	private double membros = 0;
	private HashMap<String, Object> mapChat = new HashMap<>();
	private double versionCode = 0;
	private String device = "";
	private HashMap<String, Object> response = new HashMap<>();
	private String Name = "";
	private String token = "";
	private double position_number = 0;
	private double tm_difference = 0;
	private String Message = "";
	private double Tempo = 0;
	private String Device = "";
	private HashMap<String, Object> backup = new HashMap<>();
	private String chatKey = "";
	private boolean showAds = false;
	private HashMap<String, Object> mi = new HashMap<>();
	private String cor = "";
	private boolean dark = false;
	private String update_version = "";
	private String current_version = "";
	private String package_name = "";
	
	private ArrayList<HashMap<String, Object>> contas = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> chat = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> people = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listChat = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> chatDB = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> Shorts = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> notification = new ArrayList<>();
	private ArrayList<String> str = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listStatus = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> getStatus = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> Restore = new ArrayList<>();
	private ArrayList<String> isBackup = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout tablayout;
	private LinearLayout base;
	private LinearLayout trash;
	private LinearLayout layouts;
	private LinearLayout layout1;
	private LinearLayout layout2;
	private LinearLayout layout3;
	private ListView listview1;
	private ListView listview2;
	private TextView textview3;
	private LinearLayout _drawer_linear1;
	private LinearLayout _drawer_linear2;
	private LinearLayout _drawer_linear7;
	private LinearLayout _drawer_linear9;
	private ImageView _drawer_imageview1;
	private TextView _drawer_textview1;
	private LinearLayout _drawer_linear_edit_profile;
	private LinearLayout _drawer_linear_groups;
	private LinearLayout _drawer_linear11;
	private LinearLayout _drawer_linear12;
	private ImageView _drawer_imageview3;
	private TextView _drawer_textview3;
	private ImageView _drawer_imageview5;
	private TextView _drawer_textview6;
	private ImageView _drawer_imageview7;
	private TextView _drawer_textview8;
	private ImageView _drawer_imageview8;
	private TextView _drawer_textview9;
	private LinearLayout _drawer_linear_settings;
	private LinearLayout _drawer_linear_about;
	private LinearLayout _drawer_linear10;
	private LinearLayout _drawer_linear_finish;
	private ImageView _drawer_imageview2;
	private TextView _drawer_textview2;
	private ImageView _drawer_imageabout;
	private TextView _drawer_textaboit;
	private ImageView _drawer_imageview6;
	private TextView _drawer_textview7;
	
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private TimerTask Loading;
	private SharedPreferences data;
	private FirebaseAuth GoogleLogin;
	private OnCompleteListener<AuthResult> _GoogleLogin_create_user_listener;
	private OnCompleteListener<AuthResult> _GoogleLogin_sign_in_listener;
	private OnCompleteListener<Void> _GoogleLogin_reset_password_listener;
	private OnCompleteListener<Void> GoogleLogin_updateEmailListener;
	private OnCompleteListener<Void> GoogleLogin_updatePasswordListener;
	private OnCompleteListener<Void> GoogleLogin_emailVerificationSentListener;
	private OnCompleteListener<Void> GoogleLogin_deleteUserListener;
	private OnCompleteListener<Void> GoogleLogin_updateProfileListener;
	private OnCompleteListener<AuthResult> GoogleLogin_phoneAuthListener;
	private OnCompleteListener<AuthResult> GoogleLogin_googleSignInListener;
	private Intent intent = new Intent();
	private Calendar date = Calendar.getInstance();
	private SharedPreferences fhoto;
	private SharedPreferences name;
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private DatabaseReference Digitando = _firebase.getReference("Digitando");
	private ChildEventListener _Digitando_child_listener;
	private AlertDialog.Builder Dialog;
	private AlertDialog.Builder Dialog2;
	private DatabaseReference Esperando = _firebase.getReference("Esperando");
	private ChildEventListener _Esperando_child_listener;
	private DatabaseReference Short = _firebase.getReference("Shorts");
	private ChildEventListener _Short_child_listener;
	private SharedPreferences fcm;
	private OnCompleteListener ClouMessaging_onCompleteListener;
	private TimerTask timer;
	private Intent filePicker = new Intent(Intent.ACTION_GET_CONTENT);
	private DatabaseReference Status = _firebase.getReference("Status");
	private ChildEventListener _Status_child_listener;
	private SharedPreferences status;
	private DatabaseReference Backup = _firebase.getReference("Chat");
	private ChildEventListener _Backup_child_listener;
	private Calendar dateNow = Calendar.getInstance();
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.home);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		_fab = findViewById(R.id._fab);
		_drawer = findViewById(R.id._drawer);
		ActionBarDrawerToggle _toggle = new ActionBarDrawerToggle(HomeActivity.this, _drawer, _toolbar, R.string.app_name, R.string.app_name);
		_drawer.addDrawerListener(_toggle);
		_toggle.syncState();
		
		LinearLayout _nav_view = findViewById(R.id._nav_view);
		
		linear_background = findViewById(R.id.linear_background);
		tablayout = findViewById(R.id.tablayout);
		base = findViewById(R.id.base);
		trash = findViewById(R.id.trash);
		layouts = findViewById(R.id.layouts);
		layout1 = findViewById(R.id.layout1);
		layout2 = findViewById(R.id.layout2);
		layout3 = findViewById(R.id.layout3);
		listview1 = findViewById(R.id.listview1);
		listview2 = findViewById(R.id.listview2);
		textview3 = findViewById(R.id.textview3);
		_drawer_linear1 = _nav_view.findViewById(R.id.linear1);
		_drawer_linear2 = _nav_view.findViewById(R.id.linear2);
		_drawer_linear7 = _nav_view.findViewById(R.id.linear7);
		_drawer_linear9 = _nav_view.findViewById(R.id.linear9);
		_drawer_imageview1 = _nav_view.findViewById(R.id.imageview1);
		_drawer_textview1 = _nav_view.findViewById(R.id.textview1);
		_drawer_linear_edit_profile = _nav_view.findViewById(R.id.linear_edit_profile);
		_drawer_linear_groups = _nav_view.findViewById(R.id.linear_groups);
		_drawer_linear11 = _nav_view.findViewById(R.id.linear11);
		_drawer_linear12 = _nav_view.findViewById(R.id.linear12);
		_drawer_imageview3 = _nav_view.findViewById(R.id.imageview3);
		_drawer_textview3 = _nav_view.findViewById(R.id.textview3);
		_drawer_imageview5 = _nav_view.findViewById(R.id.imageview5);
		_drawer_textview6 = _nav_view.findViewById(R.id.textview6);
		_drawer_imageview7 = _nav_view.findViewById(R.id.imageview7);
		_drawer_textview8 = _nav_view.findViewById(R.id.textview8);
		_drawer_imageview8 = _nav_view.findViewById(R.id.imageview8);
		_drawer_textview9 = _nav_view.findViewById(R.id.textview9);
		_drawer_linear_settings = _nav_view.findViewById(R.id.linear_settings);
		_drawer_linear_about = _nav_view.findViewById(R.id.linear_about);
		_drawer_linear10 = _nav_view.findViewById(R.id.linear10);
		_drawer_linear_finish = _nav_view.findViewById(R.id.linear_finish);
		_drawer_imageview2 = _nav_view.findViewById(R.id.imageview2);
		_drawer_textview2 = _nav_view.findViewById(R.id.textview2);
		_drawer_imageabout = _nav_view.findViewById(R.id.imageabout);
		_drawer_textaboit = _nav_view.findViewById(R.id.textaboit);
		_drawer_imageview6 = _nav_view.findViewById(R.id.imageview6);
		_drawer_textview7 = _nav_view.findViewById(R.id.textview7);
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		GoogleLogin = FirebaseAuth.getInstance();
		fhoto = getSharedPreferences("fhoto", Activity.MODE_PRIVATE);
		name = getSharedPreferences("name", Activity.MODE_PRIVATE);
		Dialog = new AlertDialog.Builder(this);
		Dialog2 = new AlertDialog.Builder(this);
		fcm = getSharedPreferences("fcm", Activity.MODE_PRIVATE);
		filePicker.setType("*/*");
		filePicker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		status = getSharedPreferences("status", Activity.MODE_PRIVATE);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		listview1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (chat.get((int)_position).containsKey("membros")) {
					data.edit().putString("membros", chat.get((int)_position).get("membros").toString()).commit();
				} else {
					data.edit().putString("membros", "").commit();
				}
				data.edit().putString(chat.get((int)_position).get("chat-key").toString(), String.valueOf((long)(Double.parseDouble(chat.get((int)_position).get("tamanho").toString())))).commit();
				data.edit().putString("recente", chat.get((int)_position).get("recente").toString()).commit();
				intent.putExtra("chat-key", chat.get((int)_position).get("chat-key").toString());
				intent.setClass(getApplicationContext(), ChatActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				chatDB = new Gson().fromJson(chat.get((int)_position).get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				if (chat.get((int)_position).containsKey("membros")) {
					Dialog.setTitle("Options");
					Dialog.setMessage("Do you really want to leave this group?");
					Dialog.setPositiveButton("Leave", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							mapChat = new HashMap<>();
							mapChat.put("nome", data.getString("nome", ""));
							mapChat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
							mapChat.put("eventos", " left the group");
							chatDB.add(mapChat);
							_ProgresbarShow("Leaving the group...");
							map = new HashMap<>();
							map.put("membros", chat.get((int)_position).get("membros").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""));
							map.put("eventos", " left the group");
							map.put("mostar_eventos", "true");
							map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
							map.put("último", data.getString("nome", ""));
							map.put("visto", "false");
							map.put("chat", new Gson().toJson(chatDB));
							Chat.child(chat.get((int)_position).get("chat-key").toString()).updateChildren(map);
							Loading = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											chat.remove((int)(_position));
											listview1.setAdapter(new Listview1Adapter(chat));
											((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
											_ProgresbarDimiss();
										}
									});
								}
							};
							_timer.schedule(Loading, (int)(3500));
						}
					});
					Dialog.create().show();
				} else {
					Dialog.setTitle("Options");
					Dialog.setMessage("Are you sure you want to delete this conversation?");
					Dialog.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							_ProgresbarShow("Deleting...");
							Chat.child(chat.get((int)_position).get("chat-key").toString()).removeValue();
							data.edit().putString("backup", data.getString("backup", "").replace(chat.get((int)_position).get("chat-key").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()), "")).commit();
							Loading = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											chat.remove((int)(_position));
											map = new HashMap<>();
											map.put("backup", data.getString("backup", ""));
											Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
											listview1.setAdapter(new Listview1Adapter(chat));
											((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
											_ProgresbarDimiss();
										}
									});
								}
							};
							_timer.schedule(Loading, (int)(3500));
						}
					});
					Dialog.create().show();
				}
				return true;
			}
		});
		
		listview2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (listStatus.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					getStatus = new Gson().fromJson(listStatus.get((int)_position).get("status").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					if (getStatus.size() > 0) {
						intent.putExtra("childkey", listStatus.get((int)_position).get("childkey").toString());
						intent.putExtra("status", listStatus.get((int)_position).get("status").toString());
						intent.putExtra("uid", listStatus.get((int)_position).get("uid").toString());
						intent.setClass(getApplicationContext(), StatusActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
					} else {
						Dialog = new
						AlertDialog.Builder(HomeActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
						Dialog.setTitle("Options");
						Dialog.setMessage("What do you want to post?");
						Dialog.setPositiveButton("Photo", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								startActivityForResult(filePicker, REQ_CD_FILEPICKER);
							}
						});
						Dialog.setNegativeButton("Text", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								intent.setClass(getApplicationContext(), TextoActivity.class);
								intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
								startActivity(intent);
							}
						});
						Dialog.create().show();
					}
				} else {
					intent.putExtra("childkey", listStatus.get((int)_position).get("childkey").toString());
					intent.putExtra("status", listStatus.get((int)_position).get("status").toString());
					intent.putExtra("uid", listStatus.get((int)_position).get("uid").toString());
					intent.setClass(getApplicationContext(), StatusActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				}
			}
		});
		
		_fab.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (position_number == 0) {
					data.edit().putString("create", "true").commit();
					data.edit().remove("membros").commit();
					intent.setClass(getApplicationContext(), UsersActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				} else {
					if (position_number == 1) {
						Dialog.setTitle("Options");
						Dialog.setMessage("What do you want to post?");
						Dialog.setPositiveButton("Photo", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								startActivityForResult(filePicker, REQ_CD_FILEPICKER);
							}
						});
						Dialog.setNegativeButton("Text", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								intent.setClass(getApplicationContext(), TextoActivity.class);
								intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
								startActivity(intent);
							}
						});
						Dialog.create().show();
					}
				}
			}
		});
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						_drawer_textview1.setText(_childValue.get("nome").toString());
						if (!_childValue.get("foto").toString().equals("")) {
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(_drawer_imageview1);
							
							
							
						}
						data.edit().putString("nome", _childValue.get("nome").toString()).commit();
						data.edit().putString("foto", _childValue.get("foto").toString()).commit();
						if (_childValue.get("nome").toString().equals("")) {
							
							final AlertDialog dialog = new AlertDialog.Builder(HomeActivity.this).create();
							LayoutInflater inflater = getLayoutInflater();
							
							View convertView = (View) inflater.inflate(R.layout.layout_edit_name, null);
							dialog.setView(convertView);
							
							
							
							
							LinearLayout edittext = 
							(LinearLayout)
							convertView.findViewById(R.id.linear2);
							
							
							Button btn1 = (Button) convertView.findViewById(R.id.button1);//on custome_dialog
							
							
							final EditText myedit = new EditText(HomeActivity.this); myedit.setHint("Type your name here"); myedit.setLayoutParams(new LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT)); edittext.addView(myedit);
							
							dialog.setCancelable(false);
							btn1.setOnClickListener(new View.OnClickListener() {
								public void onClick(View v) {
									
									Name = myedit.getText().toString().trim();
									if (Name.trim().equals("")) {
										SKUtil.showMessage(getApplicationContext(), "Enter your name");
									} else {
										map = new HashMap<>();
										map.put("nome", Name.trim());
										Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
										dialog.dismiss();
									}
								}
								
							});
							dialog.show();
						} else {
							if (!(!data.getString("childkey", "").equals("") || FirebaseAuth.getInstance().getCurrentUser().getEmail().equals("playside.studio@gmail.com"))) {
								
							}
						}
						if (data.getString("restored", "").equals("")) {
							if (!_childValue.get("nome").toString().equals("")) {
								Restore = new Gson().fromJson(_childValue.get("backup").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								Position = 0;
								for(int _repeat139 = 0; _repeat139 < (int)(Restore.size()); _repeat139++) {
									name.edit().putString(Restore.get((int)Position).get("uid").toString(), Restore.get((int)Position).get("nome").toString()).commit();
									fhoto.edit().putString(Restore.get((int)Position).get("uid").toString(), Restore.get((int)Position).get("foto").toString()).commit();
									Position++;
								}
								data.edit().putString("restored", "true").commit();
								_ProgresbarShow("Loading...");
								Loading = new TimerTask() {
									@Override
									public void run() {
										runOnUiThread(new Runnable() {
											@Override
											public void run() {
												_ProgresbarDimiss();
												if (listview2 != null && listview2.getAdapter() != null) {
													((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
												}
											}
										});
									}
								};
								_timer.schedule(Loading, (int)(2500));
							}
						}
					}
					if (data.getString("membros", "").contains(_childKey)) {
						membros++;
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						_drawer_textview1.setText(_childValue.get("nome").toString());
						if (!_childValue.get("foto").toString().equals("")) {
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(_drawer_imageview1);
							
							
							
						}
						data.edit().putString("nome", _childValue.get("nome").toString()).commit();
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						date = Calendar.getInstance();
						_PrivateChat(_childValue, _childKey);
					}
					if (_childValue.containsKey("membros")) {
						if (_childValue.get("membros").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							_PublicChat(_childValue, _childKey);
						}
						if (_childKey.equals(data.getString("childkey", ""))) {
							chatDB = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							final com.google.android.material.bottomsheet.BottomSheetDialog bs_base = new com.google.android.material.bottomsheet.BottomSheetDialog(HomeActivity.this);
							
							View layBase = getLayoutInflater().inflate(R.layout.layout_enter_room, null);
							
							bs_base.setContentView(layBase);
							
							
							ImageView imageview1 = (ImageView)layBase.findViewById(R.id.imageview1);
							
							if (!_childValue.get("imagem").toString().equals("")) {
								
								Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("imagem").toString())).into(imageview1);
								
								
							}
							
							
							android.graphics.drawable.GradientDrawable JDFHBBF = new android.graphics.drawable.GradientDrawable();
							JDFHBBF.setColor(Color.parseColor("#FF2196F3"));
							JDFHBBF.setCornerRadius(100f);
							imageview1.setClipToOutline(true);
							imageview1.setBackground(JDFHBBF);
							TextView textview1 = (TextView)layBase.findViewById(R.id.textview1);
							
							
							TextView textview2 = (TextView)layBase.findViewById(R.id.textview2);
							
							textview2.setText(String.valueOf((long)(membros))+" Membros");
							
							
							TextView textview3 = (TextView)layBase.findViewById(R.id.textview3);
							
							TextView textview4 = (TextView)layBase.findViewById(R.id.textview4);
							
							
							textview1.setText(_childValue.get("nome").toString());
							
							textview3.setOnClickListener(new View.OnClickListener() {
								public void onClick(View v) {
									bs_base.dismiss();
									
									
								} });
							textview4.setOnClickListener(new View.OnClickListener() {
								public void onClick(View v) {
									bs_base.dismiss();
									
									
									mapChat = new HashMap<>();
									mapChat.put("nome", data.getString("nome", ""));
									mapChat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
									mapChat.put("eventos", " joined the group");
									chatDB.add(mapChat);
									map = new HashMap<>();
									map.put("membros", _childValue.get("membros").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
									map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
									map.put("último", data.getString("nome", ""));
									map.put("msg", "joined the group");
									map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
									map.put("duração", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
									map.put("data", "");
									map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
									map.put("visto", "false");
									map.put("eventos", " joined the group");
									map.put("mostrar_eventos", "true");
									map.put("mídia", "");
									map.put("chat", new Gson().toJson(chatDB));
									Chat.child(_childKey).updateChildren(map);
									intent.putExtra("membros", _childValue.get("membros").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
									data.edit().putString(_childKey, String.valueOf((long)(Double.parseDouble(_childValue.get("tamanho").toString())))).commit();
									data.edit().putString("chat-new", "true").commit();
									data.edit().putString("recente", _childValue.get("recente").toString()).commit();
									intent.putExtra("chat-key", _childKey);
									intent.setClass(getApplicationContext(), ChatActivity.class);
									intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
									startActivity(intent);
								} });
							bs_base.show();
							data.edit().remove("childkey").commit();
						}
					}
					listview1.setAdapter(new Listview1Adapter(chat));
					((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
				} catch(Exception _e){
				}
				try {
					_SortMap(chat, "tempo", true, true);
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						_UpdateChat(_childValue, _childKey);
					}
					if (_childValue.containsKey("membros")) {
						if (_childValue.get("membros").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							_UpdateChat(_childValue, _childKey);
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Chat.addChildEventListener(_Chat_child_listener);
		
		_Digitando_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							Writing.put(_childKey, _childValue.get("digitando").toString());
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
					}
					if (_childValue.containsKey("membros")) {
						if (_childValue.get("membros").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
								Writing.put(_childKey, _childValue.get("digitando").toString());
								((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
							}
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Digitando.addChildEventListener(_Digitando_child_listener);
		
		_Esperando_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Esperando.addChildEventListener(_Esperando_child_listener);
		
		_Short_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				Shorts.add(_childValue);
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Short.addChildEventListener(_Short_child_listener);
		
		ClouMessaging_onCompleteListener = new OnCompleteListener<InstanceIdResult>() {
			@Override
			public void onComplete(Task<InstanceIdResult> task) {
				final boolean _success = task.isSuccessful();
				final String _token = task.getResult().getToken();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Status_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					getStatus = new Gson().fromJson(_childValue.get("status").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					if (getStatus.size() > 0) {
						if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							map = new HashMap<>();
							map.put("nome", _childValue.get("nome").toString());
							map.put("foto", _childValue.get("foto").toString());
							map.put("status", _childValue.get("status").toString());
							map.put("tempo", _childValue.get("tempo").toString());
							map.put("horas", _childValue.get("horas").toString());
							map.put("uid", _childValue.get("uid").toString());
							map.put("childkey", _childKey);
							map.put("recente", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / 1000)));
							listStatus.add(map);
							_SortMap(listStatus, "recente", true, true);
							listview2.setAdapter(new Listview2Adapter(listStatus));
							((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
						}
					}
					if (status.getString(_childKey, "").equals("")) {
						status.edit().putString(_childKey, "-0").commit();
					}
					if (_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						map = new HashMap<>();
						map.put("nome", _childValue.get("nome").toString());
						map.put("foto", _childValue.get("foto").toString());
						map.put("status", _childValue.get("status").toString());
						map.put("tempo", _childValue.get("tempo").toString());
						map.put("horas", _childValue.get("horas").toString());
						map.put("uid", _childValue.get("uid").toString());
						map.put("childkey", _childKey);
						map.put("recente", "-0");
						listStatus.add((int)0, map);
						_SortMap(listStatus, "recente", true, true);
						listview2.setAdapter(new Listview2Adapter(listStatus));
						((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childValue.containsKey("atualizar")) {
						if (_childValue.get("atualizar").toString().equals("true")) {
							Position = 0;
							for(int _repeat153 = 0; _repeat153 < (int)(listStatus.size()); _repeat153++) {
								if (listStatus.get((int)Position).get("childkey").toString().equals(_childKey)) {
									if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
										listStatus.remove((int)(Position));
										listStatus.add((int)0, _childValue);
									} else {
										listStatus.remove((int)(Position));
										if (listStatus.size() > 0) {
											listStatus.add((int)1, _childValue);
										} else {
											listStatus.add(_childValue);
										}
									}
								}
								((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
								Position++;
							}
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Status.addChildEventListener(_Status_child_listener);
		
		_Backup_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Backup.addChildEventListener(_Backup_child_listener);
		
		_drawer_linear_edit_profile.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), ProfileActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		_drawer_linear_groups.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), RoomsActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		_drawer_linear11.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				data.edit().putString("create", "true").commit();
				data.edit().remove("membros").commit();
				intent.setClass(getApplicationContext(), UsersActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		_drawer_linear12.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), UsersrActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
			}
		});
		
		_drawer_linear_settings.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), SettingsActivity.class);
				startActivity(intent);
			}
		});
		
		_drawer_linear_about.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), AboutActivity.class);
				startActivity(intent);
			}
		});
		
		_drawer_linear_finish.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				FirebaseAuth.getInstance().signOut();
				intent.setClass(getApplicationContext(), LoginActivity.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				startActivity(intent);
				finish();
			}
		});
		
		GoogleLogin_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		GoogleLogin_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_GoogleLogin_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_GoogleLogin_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_GoogleLogin_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		_ViewPager_TabLayout();
		data.edit().remove("chat-new").commit();
		Loading = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						if (chat.size() > 0) {
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(Loading, (int)(0), (int)(400));
		if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
			map = new HashMap<>();
			map.put("token", token);
			Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
			data.edit().putString("token", token).commit();
		} else {
			SKUtil.showMessage(getApplicationContext(), "Unknown Error Occurred");
		}
		android.graphics.drawable.GradientDrawable EFJDGHD = new android.graphics.drawable.GradientDrawable();
		EFJDGHD.setColor(Color.parseColor("#ffffff"));
		EFJDGHD.setCornerRadius(500f);
		_drawer_imageview1.setClipToOutline(true);
		_drawer_imageview1.setBackground(EFJDGHD);
		final LinearLayout _nav_view = (LinearLayout) findViewById(R.id._nav_view); _nav_view.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT)); 
		
	}
	private ProgressDialog prog;
	{
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_FILEPICKER:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
				if (_filePath.get((int)(0)).endsWith(".png") || (_filePath.get((int)(0)).endsWith(".jpg") || (_filePath.get((int)(0)).endsWith(".gif") || _filePath.get((int)(0)).endsWith(".mp4")))) {
					intent.putExtra("path", _filePath.get((int)(0)));
					intent.setClass(getApplicationContext(), UploadActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				} else {
					SKUtil.showMessage(getApplicationContext(), "Invalid file");
				}
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		Device = Build.ID;
		if (chat.size() > 0) {
			if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
				date = Calendar.getInstance();
				map = new HashMap<>();
				map.put("online", "Online");
				map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
				map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
				map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
				map.put("backup", new Gson().toJson(chatDB));
				map.put("deviceID", Device);
				Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
			}
			try {
				_SortMap(chat, "tempo", true, true);
			} catch(Exception _e){
			}
			((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
		}
		if (listStatus.size() > 0) {
			try {
				_SortMap(listStatus, "recente", true, true);
			} catch(Exception _e){
			}
			((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
		}
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			Dialog = new
			AlertDialog.Builder(HomeActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			Dialog2 = new
			AlertDialog.Builder(HomeActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			getWindow().setStatusBarColor(0xFF212121);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
			linear_background.setBackgroundColor(0xFF1A1A1A);
			tablayout.setBackgroundColor(0xFF212121);
		} else {
			dark = false;
			fordark.edit().putString("darkmode", "false").commit();
			Dialog = new
			AlertDialog.Builder(HomeActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			Dialog2 = new
			AlertDialog.Builder(HomeActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
			linear_background.setBackgroundColor(0xFFFFFFFF);
			tablayout.setBackgroundColor(0xFF5294C3);
		}
		package_name = "com.netchat.app";
		android.content.pm.PackageManager pm = getPackageManager();
		try {
			android.content.pm.PackageInfo pinfo = getPackageManager().getPackageInfo( package_name, android.content.pm.PackageManager.GET_ACTIVITIES);
			current_version = pinfo.versionName; }
		catch (Exception e){ showMessage(e.toString()); }
		// İzin kontrolü ve isteme
		if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
			if (!Environment.isExternalStorageManager()) {
				try {
					// Düzeltilmiş intent - farklı bir action kullan
					Intent intent = new Intent();
					intent.setAction(android.provider.Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
					intent.setData(android.net.Uri.parse("package:" + getPackageName()));
					startActivity(intent);
				} catch (Exception e) {
					// Alternatif yöntem
					Intent intent = new Intent();
					intent.setAction(android.provider.Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
					startActivity(intent);
				}
			}
		}
	}
	
	@Override
	public void onStop() {
		super.onStop();
		if ((FirebaseAuth.getInstance().getCurrentUser() != null)) {
			map = new HashMap<>();
			map.put("online", "Offline");
			map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
			map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
			map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
			Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
		}
	}
	
	
	@Override
	public void onBackPressed() {
		if (_drawer.isDrawerOpen(GravityCompat.START)) {
			_drawer.closeDrawer(GravityCompat.START);
		} else {
			super.onBackPressed();
		}
	}
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(HomeActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
		}
	}
	
	
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String,Object>>(){
			public int compare(HashMap<String,Object> _compareMap1, HashMap<String,Object> _compareMap2){
				if (_isNumber) {
					int _count1 = Integer.valueOf(_compareMap1.get(_key).toString());
					int _count2 = Integer.valueOf(_compareMap2.get(_key).toString());
					if (_Ascending) {
						return _count1 < _count2 ? -1 : _count1 < _count2 ? 1 : 0;
					} else {
						return _count1 > _count2 ? -1 : _count1 > _count2 ? 1 : 0;
					}
				} else {
					if (_Ascending) {
						return (_compareMap1.get(_key).toString()).compareTo(_compareMap2.get(_key).toString());
					} else {
						return (_compareMap2.get(_key).toString()).compareTo(_compareMap1.get(_key).toString());
					}
				}
			}});
		///Use true or false blocks if sorting number of listmap
	}
	
	
	public void _Date(final double _Position, final TextView _Textview, final ArrayList<HashMap<String, Object>> _ListMap) {
		date = Calendar.getInstance();
		if (((date.getTimeInMillis() - Double.parseDouble(_ListMap.get((int)_Position).get("duração").toString())) / (24 * (60 * 60000))) == 0) {
			_Textview.setText(_ListMap.get((int)_Position).get("hora").toString());
		} else {
			
		}
	}
	
	
	public void _Sort(final double _position) {
		
	}
	
	
	public void _PrivateChat(final HashMap<String, Object> _childValue, final String _childkey) {
		map = new HashMap<>();
		map.put("chat-key", _childkey);
		map.put("msg", _childValue.get("msg").toString());
		map.put("tempo", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / 1000)));
		map.put("duração", _childValue.get("duração").toString());
		map.put("recente", _childValue.get("recente").toString());
		map.put("data", _childValue.get("data").toString());
		map.put("hora", _childValue.get("hora").toString());
		map.put("visto", _childValue.get("visto").toString());
		map.put("chat", _childValue.get("chat").toString());
		map.put("tamanho", _childValue.get("tamanho").toString());
		map.put("mídia", _childValue.get("mídia").toString());
		chat.add(map);
		Writing.put(_childkey, "");
		Datating.put(_childkey, String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
	}
	
	
	public void _PublicChat(final HashMap<String, Object> _childValue, final String _childkey) {
		map = new HashMap<>();
		map.put("nome", _childValue.get("nome").toString());
		map.put("imagem", _childValue.get("imagem").toString());
		map.put("membros", _childValue.get("membros").toString());
		map.put("último", _childValue.get("último").toString());
		map.put("chat-key", _childkey);
		map.put("msg", _childValue.get("msg").toString());
		map.put("tempo", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / 1000)));
		map.put("duração", _childValue.get("duração").toString());
		map.put("recente", _childValue.get("recente").toString());
		map.put("data", _childValue.get("data").toString());
		map.put("hora", _childValue.get("hora").toString());
		map.put("visto", _childValue.get("visto").toString());
		map.put("chat", _childValue.get("chat").toString());
		map.put("tamanho", _childValue.get("tamanho").toString());
		map.put("mídia", _childValue.get("mídia").toString());
		map.put("eventos", _childValue.get("eventos").toString());
		map.put("mostrar_eventos", _childValue.get("mostrar_eventos").toString());
		chat.add(map);
		Writing.put(_childkey, "");
		Datating.put(_childkey, String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
	}
	
	
	public void _UpdateChat(final HashMap<String, Object> _childValue, final String _childkey) {
		try {
			Position = 0;
			for(int _repeat11 = 0; _repeat11 < (int)(chat.size()); _repeat11++) {
				if (_childValue.containsKey("msg")) {
					if (chat.get((int)Position).get("chat-key").toString().equals(_childkey)) {
						if (_childValue.get("visto").toString().equals("false")) {
							chat.remove((int)(Position));
							chat.add((int)0, _childValue);
							listview1.setAdapter(new Listview1Adapter(chat));
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
						if (_childValue.get("visto").toString().equals("true")) {
							chat.get((int)Position).put("visto", "true");
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
					}
					Position++;
				}
				((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
			}
		} catch(Exception _e){
		}
	}
	
	
	public void _ViewPager_TabLayout() {
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						tablayout.setElevation((float)5);
						_app_bar.setElevation((float)0);
					}
				});
			}
		};
		_timer.schedule(timer, (int)(150));
		viewPager = new androidx.viewpager.widget.ViewPager(this); viewPager.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)); MyPagerAdapter adapter = new MyPagerAdapter(); viewPager.setAdapter(adapter); viewPager.setCurrentItem(0); 
		
		base.
		
		addView(viewPager); viewPager.addOnPageChangeListener(new androidx.viewpager.widget.ViewPager.OnPageChangeListener() { public void onPageSelected(int position) { position_number = position; 
				if (position_number == 0) {
					_fab.setImageResource(R.drawable.ic_chat_white);
				} else {
					if (position_number == 1) {
						_fab.setImageResource(R.drawable.ic_add_white);
					} else {
						if (position_number == 2) {
							
						}
					}
				}
			} @Override public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) { } @Override public void onPageScrollStateChanged(int state) { } }); tabLayout = new com.google.android.material.tabs.TabLayout(this); tabLayout.setTabGravity(tabLayout.GRAVITY_FILL); tabLayout.setSelectedTabIndicatorColor(Color.parseColor("#FFFFFF")); tabLayout.setTabTextColors(Color.parseColor("#DDEBF8"), Color.parseColor("#FFFFFF")); tabLayout.setupWithViewPager(viewPager); tablayout.addView(tabLayout); } private class MyPagerAdapter extends androidx.viewpager.widget.PagerAdapter { public int getCount() { return
			
			
			
			2
			
			
			
			; } @Override public Object instantiateItem(ViewGroup collection, int position)
		
		
		{
			
			LayoutInflater inflater = (LayoutInflater) getBaseContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View v = inflater.inflate(R.layout.empty, null);
			
			LinearLayout container = (LinearLayout) v.findViewById(R.id.linear1);
			
			
			
			if (position == 0) {
				ViewGroup parent = (ViewGroup) layout1.getParent();
				if (parent != null) {
					parent.removeView(layout1);
				}container.addView(layout1);}
			
			
			else if (position == 1) {
				ViewGroup parent = (ViewGroup) layout2.getParent();
				if (parent != null) {
					parent.removeView(layout2);
				}container.addView(layout2);}
			
			
			
			collection.addView(v, 0);
			return v;
		}
		@Override public void destroyItem(ViewGroup collection, int position, Object view) {
			collection.removeView((View) view);
			trash.addView((View) view);
		}
		@Override public CharSequence getPageTitle(int position) {
			switch (position) {
				
				
				
				
				
				case 0:
				return "Chat";
				
				case 1:
				return "Status";
				
				
				
				default:
				return null;
			}
		}
		
		
		
		
		
		
		
		
		@Override public boolean isViewFromObject(View arg0, Object arg1) { return arg0 == ((View) arg1);} @Override public Parcelable saveState() { return null; } } androidx.viewpager.widget.ViewPager viewPager; com.google.android.material.tabs.TabLayout tabLayout; private void foo() {
		
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_list_chat, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final LinearLayout linear4 = _view.findViewById(R.id.linear4);
			final ImageView icon_type_chat = _view.findViewById(R.id.icon_type_chat);
			final TextView text_user_name = _view.findViewById(R.id.text_user_name);
			final ImageView icon_checked_msg = _view.findViewById(R.id.icon_checked_msg);
			final ImageView icon_media_msg = _view.findViewById(R.id.icon_media_msg);
			final TextView text_message_user = _view.findViewById(R.id.text_message_user);
			final TextView text_date_send_msg = _view.findViewById(R.id.text_date_send_msg);
			final TextView text_size_chat = _view.findViewById(R.id.text_size_chat);
			
			try {
				icon_checked_msg.setImageResource(R.drawable.icon_checked_false);
				imageview1.setImageResource(R.drawable.icon_user_profile);
				if (fordark.getString("darkmode", "").equals("true")) {
					dark = true;
					linear1.setBackgroundColor(0xFF212121);
					text_user_name.setTextColor(0xFFFFFFFF);
					text_message_user.setTextColor(0xFFFAFAFA);
					text_date_send_msg.setTextColor(0xFFFAFAFA);
					text_size_chat.setTextColor(0xFFFAFAFA);
				} else {
					fordark.edit().putString("darkmode", "false").commit();
					dark = false;
					linear1.setBackgroundColor(0xFFEEEEEE);
					text_user_name.setTextColor(0xFF000000);
					text_message_user.setTextColor(0xFF000000);
					text_date_send_msg.setTextColor(0xFF000000);
					text_size_chat.setTextColor(0xFF000000);
				}
				if (_data.get((int)_position).containsKey("membros")) {
					icon_type_chat.setVisibility(View.VISIBLE);
				} else {
					icon_type_chat.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).containsKey("nome")) {
					text_user_name.setText(_data.get((int)_position).get("nome").toString());
					if (!_data.get((int)_position).get("imagem").toString().equals("")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("imagem").toString())).into(imageview1);
					}
					if (_data.get((int)_position).get("mostrar_eventos").toString().equals("true")) {
						if (_data.get((int)_position).get("recente").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							msg = "You".concat(_data.get((int)_position).get("eventos").toString());
						} else {
							msg = _data.get((int)_position).get("último").toString().concat(_data.get((int)_position).get("eventos").toString());
						}
					} else {
						if (_data.get((int)_position).get("recente").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							msg = "You: ".concat(_data.get((int)_position).get("msg").toString());
						} else {
							msg = _data.get((int)_position).get("último").toString().concat(": ".concat(_data.get((int)_position).get("msg").toString()));
						}
					}
				} else {
					msg = _data.get((int)_position).get("msg").toString();
					if (name.getString(_data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), "").equals("")) {
						text_user_name.setText("Anonymous");
					} else {
						text_user_name.setText(name.getString(_data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), ""));
					}
					if (fhoto.getString(_data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), "").equals("")) {
						imageview1.setImageResource(R.drawable.icon_user_profile);
					} else {
						Glide.with(getApplicationContext()).load(Uri.parse(fhoto.getString(_data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), ""))).into(imageview1);
					}
				}
				if (Writing.get(_data.get((int)_position).get("chat-key").toString()).toString().equals("")) {
					text_message_user.setText(msg);
					text_message_user.setTextColor(0xFF757575);
					if (_data.get((int)_position).get("mídia").toString().equals("foto")) {
						icon_media_msg.setImageResource(R.drawable.icon_camera_grey);
						icon_media_msg.setVisibility(View.VISIBLE);
					} else {
						if (_data.get((int)_position).get("mídia").toString().equals("áudio")) {
							icon_media_msg.setImageResource(R.drawable.ic_mic_grey);
							icon_media_msg.setVisibility(View.VISIBLE);
						} else {
							if (_data.get((int)_position).get("mídia").toString().equals("gif")) {
								icon_media_msg.setImageResource(R.drawable.icon_gif_grey);
								icon_media_msg.setVisibility(View.VISIBLE);
							} else {
								icon_media_msg.setVisibility(View.GONE);
							}
						}
					}
				} else {
					text_message_user.setTextColor(0xFF00C853);
					text_message_user.setText(Writing.get(_data.get((int)_position).get("chat-key").toString()).toString());
					icon_media_msg.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).get("recente").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (Writing.get(_data.get((int)_position).get("chat-key").toString()).toString().equals("")) {
						icon_checked_msg.setVisibility(View.VISIBLE);
					} else {
						icon_checked_msg.setVisibility(View.GONE);
					}
					if (_data.get((int)_position).get("visto").toString().equals("true")) {
						icon_checked_msg.setImageResource(R.drawable.icon_checked_true);
					} else {
						icon_checked_msg.setImageResource(R.drawable.icon_checked_false);
					}
					text_size_chat.setVisibility(View.GONE);
				} else {
					if (!data.getString(_data.get((int)_position).get("chat-key").toString(), "").equals("")) {
						if (Double.parseDouble(_data.get((int)_position).get("tamanho").toString()) > Double.parseDouble(data.getString(_data.get((int)_position).get("chat-key").toString(), ""))) {
							text_size_chat.setText(String.valueOf((long)(Double.parseDouble(_data.get((int)_position).get("tamanho").toString()) - Double.parseDouble(data.getString(_data.get((int)_position).get("chat-key").toString(), "")))));
							text_size_chat.setVisibility(View.VISIBLE);
						} else {
							text_size_chat.setVisibility(View.GONE);
						}
					}
					icon_checked_msg.setVisibility(View.GONE);
				}
				if (Double.parseDouble(Datating.get(_data.get((int)_position).get("chat-key").toString()).toString()) == 0) {
					text_date_send_msg.setText(_data.get((int)_position).get("hora").toString());
				} else {
					if (Double.parseDouble(Datating.get(_data.get((int)_position).get("chat-key").toString()).toString()) < 2) {
						text_date_send_msg.setText("Yesterday");
					} else {
						text_date_send_msg.setText(_data.get((int)_position).get("data").toString());
					}
				}
				if (!isBackup.contains(text_user_name.getText().toString())) {
					if (!_data.get((int)_position).containsKey("nome")) {
						if (!text_user_name.getText().toString().equals("Anônimo")) {
							map = new HashMap<>();
							map.put("nome", text_user_name.getText().toString());
							map.put("foto", fhoto.getString(_data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), ""));
							map.put("uid", _data.get((int)_position).get("chat-key").toString().replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""));
							chatDB.add(map);
							isBackup.add(text_user_name.getText().toString());
						}
					}
				}
				android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
				IABHDBA.setColor(Color.parseColor("#ffffff"));
				IABHDBA.setCornerRadius(100f);
				imageview1.setClipToOutline(true);
				imageview1.setBackground(IABHDBA);
				
				imageview1.setElevation(0f);
				
				android.graphics.drawable.GradientDrawable ICHHEBF = new android.graphics.drawable.GradientDrawable();
				ICHHEBF.setColor(Color.parseColor("#FF00C853"));
				ICHHEBF.setCornerRadius(100);
				text_size_chat.setBackground(ICHHEBF);
			} catch(Exception _e){
			}
			
			return _view;
		}
	}
	
	public class Listview2Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview2Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_list_status, null);
			}
			
			final LinearLayout linear_add_status = _view.findViewById(R.id.linear_add_status);
			final LinearLayout linear11 = _view.findViewById(R.id.linear11);
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final de.hdodenhof.circleimageview.CircleImageView circleimageview3 = _view.findViewById(R.id.circleimageview3);
			final LinearLayout linear7 = _view.findViewById(R.id.linear7);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final LinearLayout linear9 = _view.findViewById(R.id.linear9);
			final LinearLayout linear10 = _view.findViewById(R.id.linear10);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			final TextView textview2 = _view.findViewById(R.id.textview2);
			final TextView textview3 = _view.findViewById(R.id.textview3);
			final de.hdodenhof.circleimageview.CircleImageView circleimageview2 = _view.findViewById(R.id.circleimageview2);
			final de.hdodenhof.circleimageview.CircleImageView circleimageview1 = _view.findViewById(R.id.circleimageview1);
			final TextView text_status = _view.findViewById(R.id.text_status);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final LinearLayout linear4 = _view.findViewById(R.id.linear4);
			final TextView text_user_name = _view.findViewById(R.id.text_user_name);
			final TextView text_message_user = _view.findViewById(R.id.text_message_user);
			
			try {
				getStatus = new Gson().fromJson(_data.get((int)_position).get("status").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				linear_add_status.setVisibility(View.GONE);
				linear11.setVisibility(View.GONE);
				if (_position == 0) {
					linear_add_status.setVisibility(View.VISIBLE);
				}
				if (_position == 1) {
					linear11.setVisibility(View.VISIBLE);
				}
				if (_data.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					text_user_name.setText("My statuses");
					if (getStatus.size() > 0) {
						linear1.setVisibility(View.VISIBLE);
						linear_add_status.setVisibility(View.GONE);
						if (getStatus.get((int)getStatus.size() - 1).get("tipo").toString().equals("texto")) {
							text_status.setText(getStatus.get((int)getStatus.size() - 1).get("descrição").toString());
						} else {
							Glide.with(getApplicationContext()).load(Uri.parse(getStatus.get((int)getStatus.size() - 1).get("url").toString())).into(circleimageview1);
							Glide.with(getApplicationContext()).load(Uri.parse(getStatus.get((int)getStatus.size() - 1).get("url").toString())).into(circleimageview2);
						}
					} else {
						linear_add_status.setVisibility(View.VISIBLE);
						linear1.setVisibility(View.GONE);
					}
				} else {
					if (getStatus.size() > 0) {
						if (getStatus.get((int)getStatus.size() - 1).get("tipo").toString().equals("texto")) {
							text_status.setText(getStatus.get((int)getStatus.size() - 1).get("descrição").toString());
						} else {
							Glide.with(getApplicationContext()).load(Uri.parse(getStatus.get((int)getStatus.size() - 1).get("url").toString())).into(circleimageview1);
							Glide.with(getApplicationContext()).load(Uri.parse(getStatus.get((int)getStatus.size() - 1).get("url").toString())).into(circleimageview2);
						}
						text_user_name.setText(_data.get((int)_position).get("nome").toString());
						linear_add_status.setVisibility(View.GONE);
						linear1.setVisibility(View.VISIBLE);
					} else {
						linear_add_status.setVisibility(View.GONE);
						linear1.setVisibility(View.GONE);
					}
				}
				if (status.getString(_data.get((int)_position).get("childkey").toString(), "").equals("")) {
					if (getStatus.get((int)getStatus.size() - 1).get("tipo").toString().equals("texto")) {
						text_status.setVisibility(View.VISIBLE);
						circleimageview1.setVisibility(View.GONE);
						circleimageview2.setVisibility(View.GONE);
						cor = getStatus.get((int)getStatus.size() - 1).get("cor").toString();
						android.graphics.drawable.GradientDrawable GEHFIGF = new android.graphics.drawable.GradientDrawable();
						GEHFIGF.setColor(Color.parseColor(cor));
						GEHFIGF.setCornerRadius(100);
						GEHFIGF.setStroke(8, Color.parseColor("#FF00E5FF"));
						text_status.setBackground(GEHFIGF);
					} else {
						circleimageview1.setVisibility(View.VISIBLE);
						circleimageview2.setVisibility(View.GONE);
						text_status.setVisibility(View.GONE);
					}
				} else {
					if (getStatus.size() > Double.parseDouble(status.getString(_data.get((int)_position).get("childkey").toString(), ""))) {
						if (getStatus.get((int)getStatus.size() - 1).get("tipo").toString().equals("texto")) {
							text_status.setVisibility(View.VISIBLE);
							circleimageview1.setVisibility(View.GONE);
							circleimageview2.setVisibility(View.GONE);
							cor = getStatus.get((int)getStatus.size() - 1).get("cor").toString();
							android.graphics.drawable.GradientDrawable GEHFIGF = new android.graphics.drawable.GradientDrawable();
							GEHFIGF.setColor(Color.parseColor(cor));
							GEHFIGF.setCornerRadius(100);
							GEHFIGF.setStroke(8, Color.parseColor("#FF00E5FF"));
							text_status.setBackground(GEHFIGF);
						} else {
							circleimageview1.setVisibility(View.VISIBLE);
							circleimageview2.setVisibility(View.GONE);
							text_status.setVisibility(View.GONE);
						}
					} else {
						if (getStatus.get((int)getStatus.size() - 1).get("tipo").toString().equals("texto")) {
							text_status.setVisibility(View.VISIBLE);
							circleimageview1.setVisibility(View.GONE);
							circleimageview2.setVisibility(View.GONE);
							cor = getStatus.get((int)getStatus.size() - 1).get("cor").toString();
							android.graphics.drawable.GradientDrawable GEHFIGF = new android.graphics.drawable.GradientDrawable();
							GEHFIGF.setColor(Color.parseColor(cor));
							GEHFIGF.setCornerRadius(100);
							GEHFIGF.setStroke(8, Color.parseColor("#FFBBDEFB"));
							text_status.setBackground(GEHFIGF);
						} else {
							circleimageview2.setVisibility(View.VISIBLE);
							circleimageview1.setVisibility(View.GONE);
							text_status.setVisibility(View.GONE);
						}
					}
				}
				dateNow = Calendar.getInstance();
				date.setTimeInMillis((long)(Double.parseDouble(_data.get((int)_position).get("tempo").toString())));
				Tempo = dateNow.getTimeInMillis() - Double.parseDouble(_data.get((int)_position).get("tempo").toString());
				if (Tempo < 60000) {
					if ((Tempo / 1000) < 2) {
						text_message_user.setText("Just now");
					} else {
						text_message_user.setText(String.valueOf((long)(Tempo / 1000)).concat(" seconds ago"));
					}
				} else {
					if (Tempo < (60 * 60000)) {
						if ((Tempo / 60000) < 2) {
							text_message_user.setText("a few minutes ago");
						} else {
							text_message_user.setText(String.valueOf((long)(Tempo / 60000)).concat(" minutes ago"));
						}
					} else {
						if (_data.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (new SimpleDateFormat("dd").format(dateNow.getTime()).equals(new SimpleDateFormat("dd").format(date.getTime()))) {
								text_message_user.setText("Last updated today".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
							} else {
								text_message_user.setText("Last updated yesterday".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
							}
						} else {
							if (new SimpleDateFormat("dd").format(dateNow.getTime()).equals(new SimpleDateFormat("dd").format(date.getTime()))) {
								text_message_user.setText("Today".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
							} else {
								text_message_user.setText("Yesterday".concat(new SimpleDateFormat("HH:mm").format(date.getTime())));
							}
						}
					}
				}
			} catch(Exception _e){
			}
			if (fordark.getString("darkmode", "").equals("true")) {
				dark = true;
				linear11.setBackgroundColor(0xFF1A1A1A);
				linear_add_status.setBackgroundColor(0xFF212121);
				linear1.setBackgroundColor(0xFF212121);
				textview1.setTextColor(0xFFFFFFFF);
				text_user_name.setTextColor(0xFFFFFFFF);
				textview2.setTextColor(0xFFEEEEEE);
				textview3.setTextColor(0xFFEEEEEE);
				text_status.setTextColor(0xFFFFFFFF);
				text_user_name.setTextColor(0xFFFFFFFF);
				text_message_user.setTextColor(0xFFEEEEEE);
				textview3.setTextColor(0xFFFFFFFF);
			} else {
				fordark.edit().putString("darkmode", "false").commit();
				dark = false;
				linear11.setBackgroundColor(0xFF757575);
				linear_add_status.setBackgroundColor(0xFFFFFFFF);
				linear1.setBackgroundColor(0xFFFFFFFF);
				textview1.setTextColor(0xFF000000);
				text_user_name.setTextColor(0xFF000000);
				textview2.setTextColor(0xFF424242);
				textview3.setTextColor(0xFF424242);
				text_status.setTextColor(0xFF424242);
				text_user_name.setTextColor(0xFF000000);
				text_message_user.setTextColor(0xFF424242);
				textview3.setTextColor(0xFF000000);
			}
			
			return _view;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}